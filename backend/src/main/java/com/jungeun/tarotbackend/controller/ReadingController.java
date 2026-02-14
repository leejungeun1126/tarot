package com.jungeun.tarotbackend.controller;

import com.jungeun.tarotbackend.dto.request.reading.ReadingCommentRequestDTO;
import com.jungeun.tarotbackend.dto.request.reading.ReadingResultRequestDTO;
import com.jungeun.tarotbackend.dto.request.reading.ReadingTodayRequestDTO;
import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingResultResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingTopQuestionListResponseDTO;
import com.jungeun.tarotbackend.entity.user.User;
import com.jungeun.tarotbackend.security.UserPrincipal;
import com.jungeun.tarotbackend.security.utils.SecurityUtils;
import com.jungeun.tarotbackend.service.ReadingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reading")
@Log4j2
@RequiredArgsConstructor
public class ReadingController {
  private final ReadingService readingService;
  private final SecurityUtils securityUtils;

  @PostMapping("/today-result")
  public ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> readingTodayResult(@RequestBody ReadingTodayRequestDTO requestBody){

    User user = securityUtils.getCurrentUser();
    return readingService.readingTodayResult(user, requestBody);
  }

  @PostMapping("/result")
  public ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> readingResult(
      @RequestBody @Valid ReadingResultRequestDTO requestBody) {

    User user = securityUtils.getCurrentUser();
    log.info(user.toString());
    log.info(requestBody.toString());
    return readingService.readingResult(user, requestBody);
  }

  @GetMapping("/{uuid}")
  public ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> getPublic(
      @PathVariable String uuid,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    return readingService.readingUuid(uuid, principal);
  }

  @GetMapping("/{uuid}/private")
  public ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> getPrivate(
      @PathVariable String uuid,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    return readingService.readingUuid(uuid, principal);
  }

  @PatchMapping("/{uuid}/comment")
  public ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> updateCommentByUuid(
      @PathVariable String uuid,
      @RequestBody @Valid ReadingCommentRequestDTO requestBody,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    return readingService.updateCommentByUuid(uuid, requestBody, principal);
  }

  @PatchMapping("/{uuid}/bookmark")
  public ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> toggleBookmark(
      @PathVariable String uuid,
      @AuthenticationPrincipal UserPrincipal principal
  ) {
    return readingService.toggleBookmarkByUuid(uuid, principal);
  }

  @GetMapping("/top-questions")
  public ResponseEntity<ResponseDTO<ReadingTopQuestionListResponseDTO>> topQuestions() {
    return readingService.topQuestionsLastMonth();
  }
}