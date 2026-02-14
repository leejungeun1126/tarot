package com.jungeun.tarotbackend.dto.response.reading;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadingCategoryWithQuestionDTO {
  private Long id;
  private String typeEn;
  private String typeKr;
  private String category;
  private String image;
  private String description;
  private int sortOrder;
  private List<ReadingQuestionResponseDTO> readingQuestionList;
}
