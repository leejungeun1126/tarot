package com.jungeun.tarotbackend.dto.response.reading;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.entity.reading.ReadingCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Data
@AllArgsConstructor
@Builder
public class ReadingCategoryResponseDTO {
  private Long id;
  private String typeEn;
  private String typeKr;
  private String category;
  private String description;
  private Integer sortOrder;
  private List<ReadingQuestionResponseDTO> readingQuestionList;

  // 엔티티 → DTO 변환
  public static ReadingCategoryResponseDTO entityToDTO(ReadingCategory readingCategory) {
    return ReadingCategoryResponseDTO.builder()
        .id(readingCategory.getId())
        .typeEn(readingCategory.getTypeEn().name())
        .typeKr(readingCategory.getTypeKr())
        .category(readingCategory.getCategory())
        .description(readingCategory.getDescription())
        .sortOrder(readingCategory.getSortOrder())
        .build();
  }

  public static ResponseEntity<ResponseDTO<ReadingCategoryResponseDTO>> success(ReadingCategory readingCategory) {
    ReadingCategoryResponseDTO dto = entityToDTO(readingCategory);
    return ResponseDTO.success(dto);
  }
}
