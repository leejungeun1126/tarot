package com.jungeun.tarotbackend.dto.response.reading;

import com.jungeun.tarotbackend.entity.reading.ReadingCategory;
import com.jungeun.tarotbackend.entity.reading.ReadingQuestion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadingQuestionResponseDTO {
  private Long readingCategoryId;
  private String questionType;
  private String questionText;
  private int sortOrder;

  // 엔티티 → DTO 변환
  public static ReadingQuestionResponseDTO entityToDTO(ReadingQuestion readingquestion) {
    return ReadingQuestionResponseDTO.builder()
        .readingCategoryId(readingquestion.getReadingCategory().getId())
        .questionType(readingquestion.getQuestionType())
        .questionText(readingquestion.getQuestionText())
        .sortOrder(readingquestion.getSortOrder())
        .build();
  }
}
