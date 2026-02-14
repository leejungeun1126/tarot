package com.jungeun.tarotbackend.dto.request.reading;

import lombok.Data;

@Data
public class ReadingTodayRequestDTO {
  private Long cardId;
  private boolean reverse;
}
