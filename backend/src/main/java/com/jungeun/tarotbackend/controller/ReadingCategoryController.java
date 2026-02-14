package com.jungeun.tarotbackend.controller;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingCategoryListResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingQuestionListResponseDTO;
import com.jungeun.tarotbackend.service.ReadingCategoryService;
import com.jungeun.tarotbackend.service.ReadingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/category")
@Log4j2
@RequiredArgsConstructor
public class ReadingCategoryController {
  private final ReadingService readingService;
  private final ReadingCategoryService readingCategoryService;

  @GetMapping("/category-list")
  public ResponseEntity<ResponseDTO<ReadingCategoryListResponseDTO>> readingCategoryList() {
    return readingCategoryService.readingCategoryList();
  }

  @GetMapping("/question-list")
  public ResponseEntity<ResponseDTO<ReadingQuestionListResponseDTO>> readingQuestionList() {
    return readingCategoryService.readingQuestionList();
  }
}