package com.jungeun.tarotbackend.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jungeun.tarotbackend.dto.request.reading.ReadingCommentRequestDTO;
import com.jungeun.tarotbackend.dto.request.reading.ReadingResultRequestDTO;
import com.jungeun.tarotbackend.dto.request.reading.ReadingTodayRequestDTO;
import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.openai.AiReadingResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingResultResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingTopQuestionItemDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingTopQuestionListResponseDTO;
import com.jungeun.tarotbackend.entity.reading.Reading;
import com.jungeun.tarotbackend.entity.reading.ReadingCategory;
import com.jungeun.tarotbackend.entity.reading.ReadingPosition;
import com.jungeun.tarotbackend.entity.tarotcard.TarotCard;
import com.jungeun.tarotbackend.entity.tarotcard.TarotCardToday;
import com.jungeun.tarotbackend.entity.user.User;
import com.jungeun.tarotbackend.repository.*;
import com.jungeun.tarotbackend.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
@Log4j2
public class ReadingServiceImpl implements ReadingService {
  private final ReadingRepository readingRepository;
  private final ReadingPositionRepository readingPositionRepository;
  private final ReadingCategoryRepository readingCategoryRepository;
  private final OpenAiService openApiService;
  private final ObjectMapper objectMapper;
  private final TarotCardRepository tarotCardRepository;
  private final TarotTodayRepository tarotTodayRepository;

  @Override
  public ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> readingTodayResult(User user, ReadingTodayRequestDTO requestDTO) {
    try {
      TarotCard tarotCard = tarotCardRepository.findById(requestDTO.getCardId()).orElse(null);
      if (tarotCard == null) return ResponseDTO.validationFail();

      TarotCardToday tarotCardToday =
          tarotTodayRepository.findByTarotCardIdAndReverse(requestDTO.getCardId(), requestDTO.isReverse());
      if (tarotCardToday == null) return ResponseDTO.validationFail();

      String uuid = UUID.randomUUID().toString();
      Reading reading = Reading.builder()
          .uuid(uuid)
          .user(user)
          .readingCategory(null)         // category nullable로 바꿨다면 OK
          .question("오늘의 운세")
          .spreadType("원카드")
          .spreadCount(1)
          .resultTitle(tarotCardToday.getTitle())
          .resultSummary(tarotCardToday.getSummary())
          .overallAdvice(tarotCardToday.getOverallAdvice())
          .resultDetail("{}")
          .comment("")
          .isBookmarked(false)
          .isDeleted(false)
          .build();
      Reading savedReading = readingRepository.save(reading);

      ReadingPosition readingPosition = ReadingPosition.builder()
          .reading(savedReading)
          .tarotCard(tarotCard)
          .isReversed(requestDTO.isReverse())
          .position(1)
          .positionName("오늘의 카드")
          .positionResult(tarotCardToday.getInterpretation())
          .positionAdvice(null) // today엔 advice 없으면 null, 있으면 넣기
          .build();

      ReadingPosition savedPos = readingPositionRepository.save(readingPosition);

      return ReadingResultResponseDTO.success(savedReading, List.of(savedPos), true);

    } catch (Exception e) {
      log.error("readingTodayResult 처리 중 오류", e);
      return ResponseDTO.databaseError();
    }
  }


  // --------------------------------------------------------------------------
  // AI 리딩 결과
  // --------------------------------------------------------------------------
  @Override
  public ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> readingResult(User user, ReadingResultRequestDTO request) {
    try {
      AiReadingResponseDTO aiResponse = generateReadingWithRetry(request, 2);

      if (!isValidAiResponse(aiResponse, request)) {
        log.warn("AI 응답 스키마 불일치: {}", aiResponse);
        return ResponseDTO.aiError();
      }

      ReadingCategory category = readingCategoryRepository.findById(request.getCategoryId())
          .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 리딩 카테고리입니다. id=" + request.getCategoryId()));

      String detailJson = objectMapper.writeValueAsString(aiResponse);
      String uuid = UUID.randomUUID().toString();

      Reading reading = Reading.builder()
          .uuid(uuid)
          .user(user)
          .readingCategory(category)
          .question(request.getQuestionText())
          .spreadType(request.getSpreadType())
          .spreadCount(request.getSpreadCount())
          .resultTitle(aiResponse.getResultTitle())
          .resultSummary(aiResponse.getResultSummary())
          .overallAdvice(aiResponse.getOverallAdvice())   // ✅ 추가
          .resultDetail(detailJson)
          .comment("")                                   // ✅ comment not null이면 기본값
          .isBookmarked(false)
          .isDeleted(false)
          .build();

      Reading savedReading = readingRepository.save(reading);

      // ai positions -> 저장용 리스트 (순서대로 1:1 매칭)
      List<AiReadingResponseDTO.Position> aiPositions = aiResponse.getPositions();
      List<ReadingResultRequestDTO.CardRequestDTO> cardList = request.getCardList();

      if (aiPositions.size() != cardList.size()) {
        return ResponseDTO.validationFail();
      }

      List<ReadingPosition> savedPositions = new ArrayList<>();

      for (int i = 0; i < aiPositions.size(); i++) {
        AiReadingResponseDTO.Position p = aiPositions.get(i);
        ReadingResultRequestDTO.CardRequestDTO cardDTO = cardList.get(i);

        TarotCard tarotCard = tarotCardRepository.findById(cardDTO.getCardId())
            .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 카드 id=" + cardDTO.getCardId()));

        ReadingPosition readingPosition = ReadingPosition.builder()
            .reading(savedReading)
            .tarotCard(tarotCard)
            .isReversed(Boolean.TRUE.equals(cardDTO.getReverse()))
            .position(p.getPosition())
            .positionName(p.getPositionName())
            .positionResult(p.getInterpretation())
            .positionAdvice(p.getAdvice())
            .build();

        savedPositions.add(readingPositionRepository.save(readingPosition));
      }

      return ReadingResultResponseDTO.success(savedReading, savedPositions, true);

    } catch (IllegalArgumentException e) {
      log.warn("ReadingResult validation error", e);
      return ResponseDTO.validationFail();

    } catch (JsonProcessingException e) {
      log.error("AI 응답 직렬화 실패", e);
      return ResponseDTO.serializeFail();

    } catch (Exception e) {
      log.error("ReadingResult 처리 중 DB 오류", e);
      return ResponseDTO.databaseError();
    }
  }


  // --------------------------------------------------------------------------
  // AI 응답 유효성 검사 (새 스키마 기준)
  // --------------------------------------------------------------------------
  @Override
  public boolean isValidAiResponse(AiReadingResponseDTO ai, ReadingResultRequestDTO request) {
    if (ai == null) return false;

    // 제목/요약 필수
    if (ai.getResultTitle() == null || ai.getResultTitle().isBlank()) return false;
    if (ai.getResultSummary() == null || ai.getResultSummary().isBlank()) return false;

    // 포지션 필수
    if (ai.getPositions() == null || ai.getPositions().isEmpty()) return false;

    // 전체 조언 필수
    if (ai.getOverallAdvice() == null || ai.getOverallAdvice().isBlank()) return false;

    // 카드 개수와 positions 개수 일치 여부
    if (ai.getPositions().size() != request.getSpreadCount()) return false;

    // 각 position의 필수 필드 체크
    boolean allValid = ai.getPositions().stream().allMatch(p ->
        p.getPosition() != null &&
            p.getPositionName() != null && !p.getPositionName().isBlank() &&
            p.getInterpretation() != null && !p.getInterpretation().isBlank() &&
            p.getAdvice() != null && !p.getAdvice().isBlank()
    );

    return allValid;
  }

  // --------------------------------------------------------------------------
  // AI 재시도 로직
  // --------------------------------------------------------------------------
  @Override
  public AiReadingResponseDTO generateReadingWithRetry(ReadingResultRequestDTO request, int maxAttempts) {
    AiReadingResponseDTO ai = null;
    Exception lastError = null;

    for (int attempt = 1; attempt <= maxAttempts; attempt++) {
      try {
        ai = openApiService.generateReading(request);

        if (isValidAiResponse(ai, request)) {
          log.info("AI 응답 정상 수신 (attempt {}/{})", attempt, maxAttempts);
          return ai;
        } else {
          log.warn("AI 응답 스키마 불일치 (attempt {}/{}): {}", attempt, maxAttempts, ai);
        }

      } catch (Exception e) {
        log.error("AI 호출 오류 (attempt {}/{}): {}", attempt, maxAttempts, e.getMessage());
        lastError = e;
      }
    }

    throw new RuntimeException("유효한 AI 응답을 여러 차례 시도했으나 받지 못했습니다.", lastError);
  }


  @Override
  @Transactional(readOnly = true)
  public ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> readingUuid(
      String uuid,
      UserPrincipal principal
  ) {
    try {
      Reading reading = readingRepository.findByUuid(uuid).orElse(null);
      if (reading == null) {
        return ResponseDTO.validationFail(); // 가능하면 notFound 계열로 바꾸기
      }
      boolean isOwner = false;
      if (principal != null && reading.getUser() != null) {
        isOwner = reading.getUser().getId().equals(principal.getUser().getId());
      }

      List<ReadingPosition> readingPositionList =
          readingPositionRepository.findAllByReadingId(reading.getId());

      return ReadingResultResponseDTO.success(reading, readingPositionList, isOwner);

    } catch (Exception e) {
      log.error("result getPublic 처리 중 DB 오류", e);
      return ResponseDTO.databaseError();
    }
  }

  @Transactional
  @Override
  public ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> updateCommentByUuid(
      String uuid,
      ReadingCommentRequestDTO requestBody,
      UserPrincipal principal
  ) {

    try {
      Reading reading = readingRepository.findByUuid(uuid)
          .orElse(null);

      if (reading == null) {
        return ResponseDTO.notFound();
      }
      if (principal == null || reading.getUser() == null) {
        return ResponseDTO.forbidden();
      }
      if (!reading.getUser().getId().equals(principal.getUser().getId())) {
        return ResponseDTO.forbidden();
      }

      reading.setComment(requestBody.getComment());

      return ReadingResultResponseDTO.success(
          reading,
          reading.getReadingPosition(),
          true
      );

    } catch (Exception e) {
      log.error("uuid comment update error", e);
      return ResponseDTO.databaseError();
    }
  }

  @Transactional
  @Override
  public ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> toggleBookmarkByUuid(String uuid, UserPrincipal principal) {
    try {
      if (principal == null || principal.getUser() == null) {
        return ResponseDTO.forbidden();
      }

      Reading reading = readingRepository.findByUuid(uuid).orElse(null);
      if (reading == null) return ResponseDTO.notFound();
      if (reading.getUser() == null) return ResponseDTO.forbidden();

      Long me = principal.getUser().getId();
      Long owner = reading.getUser().getId();
      if (!owner.equals(me)) return ResponseDTO.forbidden();

      boolean next = !Boolean.TRUE.equals(reading.getIsBookmarked());
      reading.setIsBookmarked(next);

      // dirty checking으로 저장됨
      List<ReadingPosition> readingPositionList =
          readingPositionRepository.findAllByReadingId(reading.getId());

      return ReadingResultResponseDTO.success(reading, readingPositionList, true);

    } catch (Exception e) {
      log.error("toggleBookmarkByUuid error", e);
      return ResponseDTO.databaseError();
    }
  }

  @Override
  public ResponseEntity<ResponseDTO<ReadingTopQuestionListResponseDTO>> topQuestionsLastMonth() {
    try {
      LocalDateTime from = LocalDateTime.now().minusMonths(1);

      List<ReadingTopQuestionProjection> rows =
          readingRepository.findTopQuestionsLastMonth(from, PageRequest.of(0, 10));

      List<ReadingTopQuestionItemDTO> list = rows.stream()
          .map(r -> ReadingTopQuestionItemDTO.builder()
              .question(r.getQuestion())
              .readingCategoryId(r.getReadingCategoryId())
              .category(r.getCategory())
              .typeEn(r.getTypeEn())
              .typeKr(r.getTypeKr())
              .count(r.getCnt())
              .build()
          )
          .toList();

      ReadingTopQuestionListResponseDTO dto = ReadingTopQuestionListResponseDTO.builder()
          .topQuestionList(list)
          .build();

      return ResponseDTO.success(dto);

    } catch (Exception e) {
      log.error("topQuestionsLastMonth 중 오류 발생", e);
      return ResponseDTO.databaseError();
    }
  }

}