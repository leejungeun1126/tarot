package com.jungeun.tarotbackend.dto.response.openai;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
public class AiReadingResponseDTO {

  private String resultTitle;

  private String resultSummary;

  private List<Position> positions;

  private String overallAdvice;

  @Data
  public static class Position {
    private Integer position;       // 1, 2, 3
    private String positionName;    // 과거 / 현재 / 미래 등
    private String interpretation;  // 카드 해석
    private String advice;          // 카드별 조언
  }
}
