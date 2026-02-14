package com.jungeun.tarotbackend.service;

import com.jungeun.tarotbackend.dto.request.auth.*;
import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.auth.*;
import org.springframework.http.ResponseEntity;

public interface AuthService {
  ResponseEntity<ResponseDTO<Void>> idCheck(IdCheckRequestDTO reqDTO);
  ResponseEntity<ResponseDTO<Void>> emailCertification(EmailCertificationRequestDTO reqDTO);
  ResponseEntity<ResponseDTO<Void>> checkCertification(CheckCertificationRequestDTO reqDTO);
  ResponseEntity<ResponseDTO<Void>> signUp(SignUpRequestDTO reqDTO);
  ResponseEntity<ResponseDTO<SignInResponseDTO>> signIn(SignInRequestDTO reqDTO);
}
