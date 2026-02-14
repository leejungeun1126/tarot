package com.jungeun.tarotbackend.service;

import com.jungeun.tarotbackend.dto.request.reading.ReadingCommentRequestDTO;
import com.jungeun.tarotbackend.dto.request.reading.ReadingResultRequestDTO;
import com.jungeun.tarotbackend.dto.request.reading.ReadingTodayRequestDTO;
import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.openai.AiReadingResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingResultResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingTopQuestionListResponseDTO;
import com.jungeun.tarotbackend.entity.user.User;
import com.jungeun.tarotbackend.security.UserPrincipal;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ReadingService {
  // 오늘의 운세 생성
  ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> readingTodayResult(User user, ReadingTodayRequestDTO request);

  // ai 응답
  boolean isValidAiResponse(AiReadingResponseDTO ai, ReadingResultRequestDTO request);
  // ai 재시도
  AiReadingResponseDTO generateReadingWithRetry(ReadingResultRequestDTO request, int maxAttempts);
  // 상황별 운세 생성
  ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> readingResult(User user, ReadingResultRequestDTO request);

  // 결과만 출력
  ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> readingUuid(String uuid, UserPrincipal principal);

  // 코멘트 및 북마크
  ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> updateCommentByUuid(String uuid, ReadingCommentRequestDTO requestBody, UserPrincipal principal);
  ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> toggleBookmarkByUuid(String uuid, UserPrincipal principal);

  // 많이 묻는 질문
  ResponseEntity<ResponseDTO<ReadingTopQuestionListResponseDTO>> topQuestionsLastMonth();
};
