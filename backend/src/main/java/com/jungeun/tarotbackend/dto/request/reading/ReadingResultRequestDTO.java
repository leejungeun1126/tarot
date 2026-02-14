package com.jungeun.tarotbackend.dto.request.reading;

import lombok.Data;

import java.util.List;

@Data
public class ReadingResultRequestDTO {
  private String category;
  private Long categoryId;
  private String questionText;

  private Integer spreadCount;
  private String spreadType;

  private List<CardRequestDTO> cardList;

  @Data
  public static class CardRequestDTO {
    private Long cardId;
    private String nameEn;
    private String nameKr;
    private String arcanaType;
    private Long cardNumber;
    private Integer position;
    private String positionName;
    private Boolean reverse;
    private String reverseText;
  }
}
