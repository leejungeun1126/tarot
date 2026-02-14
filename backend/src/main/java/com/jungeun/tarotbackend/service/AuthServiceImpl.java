package com.jungeun.tarotbackend.service;

import com.jungeun.tarotbackend.common.CertificationNumber;
import com.jungeun.tarotbackend.common.EmailProvider;
import com.jungeun.tarotbackend.dto.request.auth.*;
import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.auth.SignInResponseDTO;
import com.jungeun.tarotbackend.entity.email.EmailCertification;
import com.jungeun.tarotbackend.entity.term.Terms;
import com.jungeun.tarotbackend.entity.user.Role;
import com.jungeun.tarotbackend.entity.user.User;
import com.jungeun.tarotbackend.entity.user.UserTerms;
import com.jungeun.tarotbackend.repository.EmailCertificationRepository;
import com.jungeun.tarotbackend.repository.TermsRepository;
import com.jungeun.tarotbackend.repository.UserRepository;
import com.jungeun.tarotbackend.repository.UserTermsRepository;
import com.jungeun.tarotbackend.security.jwt.JwtProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Log4j2
public class AuthServiceImpl implements AuthService {
  private static final long EXPIRE_MINUTES = 5L;
  private final BCryptPasswordEncoder passwordEncoder;
  private final EmailProvider emailProvider;
  private final JwtProvider jwtProvider;
  private final UserRepository userRepository;
  private final UserTermsRepository userTermsRepository;
  private final EmailCertificationRepository emailCertificationRepository;
  private final TermsRepository termsRepository;

  @Override
  public ResponseEntity<ResponseDTO<Void>> idCheck(IdCheckRequestDTO reqDTO) {
    try {
      // 아이디 중복 체크
      String userId = reqDTO.getUsername();

      boolean isExistedId = userRepository.existsByUsername(userId);
      if (isExistedId) {
        return ResponseDTO.duplicateId();
      }

    } catch (Exception e) {
      log.error("idCheck 중 오류 발생", e);
      return ResponseDTO.databaseError();
    }
    return ResponseDTO.success(null);
  }


  @Override
  public ResponseEntity<ResponseDTO<Void>> emailCertification(EmailCertificationRequestDTO reqDTO) {
    try {
      String email = reqDTO.getUsername();

      // 이메일 중복 체크
      boolean isExistedEmail = userRepository.existsByUsername(email);
      if (isExistedEmail) return ResponseDTO.duplicateEmail();

      // 인증번호 및 만료시간 생성
      String certificationNumber = CertificationNumber.getCertificationNumber();
      String expireMinutes = String.valueOf(EXPIRE_MINUTES);
      LocalDateTime expiredAt = LocalDateTime.now().plusMinutes(EXPIRE_MINUTES);
      String formatted = expiredAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

      // 메일 전송 및 확인
      boolean isSuccess = emailProvider.sendCertificationMail(email, certificationNumber, expireMinutes, formatted);
      if (!isSuccess) return ResponseDTO.mailFail();

      // 인증코드 DB에 저장
      EmailCertification emailCertification = EmailCertification.builder()
          .email(email)
          .certificationNum(certificationNumber)
          .expiredAt(expiredAt)
          .used(false)
          .build();
      emailCertificationRepository.save(emailCertification);
    } catch (Exception e) {
      log.error("emailCertification 중 오류 발생", e);
      return ResponseDTO.databaseError();
    }
    return ResponseDTO.success(null);
  }

  @Transactional
  @Override
  public ResponseEntity<ResponseDTO<Void>> checkCertification(CheckCertificationRequestDTO reqDTO) {
    try {
      // 유저가 입력한 이메일과 인증번호
      String email = reqDTO.getUsername();
      String certificationNumber = reqDTO.getCertificationNum();

      // 인증번호 테이블에서 유저의 최근 인증번호 가져와서 비교
      Optional<EmailCertification> optional = emailCertificationRepository.findTopByEmailOrderByCreatedAtDesc(email);
      // null이면 return, 아니면 get
      if (optional.isEmpty()) return ResponseDTO.validationFail();
      EmailCertification verification = optional.get();
      // 코드 검증
      // 사용된 인증번호
      if (verification.isUsed()) return ResponseDTO.certificateFail();
      // 만료된 인증번호
      if (verification.getExpiredAt().isBefore(LocalDateTime.now()))
        return ResponseDTO.certificateFail();
      // 인증번호 불일치
      if (!verification.getCertificationNum().equals(certificationNumber))
        return ResponseDTO.certificateFail();

      // 모든 검증 통과 → 인증번호 used저장
      verification.setUsed(true);
      emailCertificationRepository.save(verification);

    } catch (Exception e) {
      log.error("checkCertification 처리 중 예외 발생. email={}", reqDTO.getUsername(), e);
      return ResponseDTO.databaseError();
    }

    return ResponseDTO.success(null);
  }

  @Override
  @Transactional
  public ResponseEntity<ResponseDTO<Void>> signUp(SignUpRequestDTO reqDTO) {
    try {
      boolean SavedUser = userRepository.existsByUsername(reqDTO.getUsername());
      if (SavedUser){
        return ResponseDTO.duplicateId();
      }

      // 최근 인증기록 가져오기
      String email = reqDTO.getUsername();
      Optional<EmailCertification> optional =
          emailCertificationRepository.findTopByEmailOrderByCreatedAtDesc(email);
      if (optional.isEmpty()) return ResponseDTO.certificateNotFound();
      EmailCertification verification = optional.get();
      // 인증이 완료되지 않은 이메일이면 회원가입 불가
      if (!verification.isUsed()) {
        return ResponseDTO.certificateFail();
      }

      // 유저 객체 생성 및 DB 저장
      User user = User.builder()
          .username(email)
          .password(passwordEncoder.encode(reqDTO.getPassword()))
          .name(reqDTO.getName())
          .role(Role.USER)
          .createdAt(LocalDateTime.now())
          .build();
      userRepository.save(user);

      // 유저 약관동의 리스트 생성 및 DB 저장
      List<String> agreedTermsId = reqDTO.getAgreedTermIds();
      User savedUser = userRepository.findByUsername(email);
      for (String id : agreedTermsId) {
        Long termId = Long.parseLong(id);
        Terms terms = termsRepository.findById(termId).orElse(null);
        if (terms == null) {
          return ResponseDTO.validationFail();
        }
        UserTerms userTerms = UserTerms.builder()
            .user(savedUser)
            .terms(terms)
            .agreedVersion(terms.getVersion())
            .isAgreed(true)
            .build();
        userTermsRepository.save(userTerms);
      }

      // 인증번호 사용 완료로 변경하여 DB 저장
      verification.setUsed(true);
      emailCertificationRepository.save(verification);

    } catch (Exception e) {
      log.error("signup 처리 중 예외 발생. requestDTO={}", reqDTO, e);
      return ResponseDTO.databaseError();
    }
    return ResponseDTO.success(null);
  }


  @Override
  public ResponseEntity<ResponseDTO<SignInResponseDTO>> signIn(SignInRequestDTO reqDTO) {
    try {
      User user = userRepository.findByUsername(reqDTO.getUsername());
      if (user == null) {
        return ResponseDTO.signInFail(); // 아이디/비번 불일치
      }

      if (!passwordEncoder.matches(reqDTO.getPassword(), user.getPassword())) {
        return ResponseDTO.signInFail(); // 아이디/비번 불일치
      }

      String token = jwtProvider.create(user.getUsername());
      return SignInResponseDTO.success(user, token);

    } catch (Exception e) {
      log.error("signIn 처리 중 예외 발생. requestDTO={}", reqDTO, e);
      return ResponseDTO.databaseError();
    }
  }
}
