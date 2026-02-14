package com.jungeun.tarotbackend.dto.response.reading;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.entity.reading.ReadingCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadingCategoryListResponseDTO {
  public List<ReadingCategoryResponseDTO> readingCategoryList;

  // 엔티티 리스트 → DTO 리스트
  public static ReadingCategoryListResponseDTO entityToDTOList(List<ReadingCategory> readingCatetoryList) {
    List<ReadingCategoryResponseDTO> dtoList = readingCatetoryList.stream()
        .map(ReadingCategoryResponseDTO::entityToDTO)
        .collect(Collectors.toList());

    return ReadingCategoryListResponseDTO.builder()
        .readingCategoryList(dtoList)
        .build();
  }

  // 리스트 응답 성공 (엔티티 리스트로 바로 받는 버전)
  public static ResponseEntity<ResponseDTO<ReadingCategoryListResponseDTO>> success(List<ReadingCategory> readingCatetoryList) {
    ReadingCategoryListResponseDTO dto = entityToDTOList(readingCatetoryList);
    return ResponseDTO.success(dto);
  }
}