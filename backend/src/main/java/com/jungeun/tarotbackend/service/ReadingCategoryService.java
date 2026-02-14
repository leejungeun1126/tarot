package com.jungeun.tarotbackend.service;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingCategoryListResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingQuestionListResponseDTO;
import org.springframework.http.ResponseEntity;

public interface ReadingCategoryService {
  ResponseEntity<ResponseDTO<ReadingCategoryListResponseDTO>> readingCategoryList();
  ResponseEntity<ResponseDTO<ReadingCategoryListResponseDTO>> readingCategoryListWithQuestion(String typeEn);

  ResponseEntity<ResponseDTO<ReadingQuestionListResponseDTO>> readingQuestionList();
  ResponseEntity<ResponseDTO<ReadingQuestionListResponseDTO>> readingQuestionListCategory(Long readingTypeId);

}
