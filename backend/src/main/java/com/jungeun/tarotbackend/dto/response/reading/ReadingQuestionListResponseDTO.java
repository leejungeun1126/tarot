package com.jungeun.tarotbackend.dto.response.reading;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.entity.reading.ReadingCategory;
import com.jungeun.tarotbackend.entity.reading.ReadingQuestion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@Builder
public class ReadingQuestionListResponseDTO {
  public List<ReadingQuestionResponseDTO> readingQuestionList;

  // 엔티티 리스트 → DTO 리스트
  public static ReadingQuestionListResponseDTO entityToDTOList(List<ReadingQuestion> readingQuestionList) {
    List<ReadingQuestionResponseDTO> dtoList = readingQuestionList.stream()
        .map(ReadingQuestionResponseDTO::entityToDTO)
        .collect(Collectors.toList());

    return ReadingQuestionListResponseDTO.builder()
        .readingQuestionList(dtoList)
        .build();
  }

  // 성공 응답
  public static ResponseEntity<ResponseDTO<ReadingQuestionListResponseDTO>> success(List<ReadingQuestion> readingQuestionList) {
    ReadingQuestionListResponseDTO dto = entityToDTOList(readingQuestionList);
    return ResponseDTO.success(dto);
  }
}