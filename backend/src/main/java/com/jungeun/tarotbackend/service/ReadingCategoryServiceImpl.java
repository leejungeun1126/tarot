package com.jungeun.tarotbackend.service;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingCategoryListResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingCategoryResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingQuestionListResponseDTO;
import com.jungeun.tarotbackend.dto.response.reading.ReadingQuestionResponseDTO;
import com.jungeun.tarotbackend.entity.reading.ReadingCategory;
import com.jungeun.tarotbackend.entity.reading.ReadingQuestion;
import com.jungeun.tarotbackend.entity.reading.ReadingType;
import com.jungeun.tarotbackend.repository.ReadingCategoryRepository;
import com.jungeun.tarotbackend.repository.ReadingQuestionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Log4j2
@RequiredArgsConstructor
public class ReadingCategoryServiceImpl implements ReadingCategoryService {
  private final ReadingCategoryRepository readingCategoryRepository;
  private final ReadingQuestionRepository readingQuestionRepository;

  @Override
  public ResponseEntity<ResponseDTO<ReadingCategoryListResponseDTO>> readingCategoryList() {
    try {
      List<ReadingCategory> list = readingCategoryRepository.findAllActive();
      return ReadingCategoryListResponseDTO.success(list);
    } catch (Exception e) {
      log.error("ReadingCategoryList 중 오류 발생", e);
      // null 리턴하지 말고, 공통 에러 응답 사용
      return ResponseDTO.databaseError();
    }
  }


  @Override
  public ResponseEntity<ResponseDTO<ReadingCategoryListResponseDTO>> readingCategoryListWithQuestion(String typeEn) {
    try {
      ReadingType readingType = ReadingType.valueOf(typeEn.toUpperCase());

      List<ReadingCategory> list =
          readingCategoryRepository.findAllActiveWithQuestionsByTypeEn(readingType);

      // 카테고리 + 그 카테고리의 질문 리스트까지 DTO로 변환
      List<ReadingCategoryResponseDTO> dtoList = list.stream()
          .map(category -> {
            // 기본 카테고리 정보 매핑
            ReadingCategoryResponseDTO categoryDto = ReadingCategoryResponseDTO.entityToDTO(category);

            // 질문 리스트 매핑
            List<ReadingQuestionResponseDTO> questionDtos = category.getQuestions().stream()
                .filter(ReadingQuestion::getIsActive) // isActive=true 만 쓰고 싶으면
                .map(ReadingQuestionResponseDTO::entityToDTO)
                .collect(Collectors.toList());

            categoryDto.setReadingQuestionList(questionDtos);
            return categoryDto;
          })
          .collect(Collectors.toList());

      ReadingCategoryListResponseDTO dto = ReadingCategoryListResponseDTO.builder()
          .readingCategoryList(dtoList)
          .build();

      return ResponseDTO.success(dto);

    } catch (IllegalArgumentException e) {
      log.error("ReadingCategoryListWithQuestion 중 오류 발생", e);
      return ResponseDTO.validationFail();
    } catch (Exception e) {
      log.error("ReadingCategoryListWithQuestion 중 오류 발생", e);
      return ResponseDTO.databaseError();
    }
  }

  @Override
  public ResponseEntity<ResponseDTO<ReadingQuestionListResponseDTO>> readingQuestionList() {
    try {
      List<ReadingQuestion> list = readingQuestionRepository
          .findAllByIsActiveTrueOrderByReadingCategoryIdAscSortOrderAsc();

      // 빈 리스트도 일단 성공 응답으로
      return ReadingQuestionListResponseDTO.success(list);

    } catch (Exception e) {
      log.error("ReadingQuestionList 중 오류 발생", e);
      return ResponseDTO.databaseError();
    }
  }

  @Override
  public ResponseEntity<ResponseDTO<ReadingQuestionListResponseDTO>> readingQuestionListCategory(Long readingCategoryId) {
    try {
      List<ReadingQuestion> list = readingQuestionRepository
          .findByReadingCategoryIdAndIsActiveTrueOrderBySortOrder(readingCategoryId);

      return ReadingQuestionListResponseDTO.success(list);

    } catch (Exception e) {
      log.error("ReadingQuestionListCategory 중 오류 발생", e);
      return ResponseDTO.databaseError();
    }
  }
}
