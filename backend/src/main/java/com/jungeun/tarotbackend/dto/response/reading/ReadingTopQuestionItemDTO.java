package com.jungeun.tarotbackend.dto.response.reading;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadingTopQuestionItemDTO {
  private String question;
  private Long readingCategoryId;

  private String category;
  private String typeEn;
  private String typeKr;

  private Long count; // 질문 등장 횟수
}
