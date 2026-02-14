package com.jungeun.tarotbackend.dto.response.archive;

import com.jungeun.tarotbackend.entity.reading.Reading;
import com.jungeun.tarotbackend.entity.reading.ReadingPosition;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Comparator;

@Getter
@AllArgsConstructor
public class ArchiveResponseDTO {
  private String uuid;
  private String resultTitle;
  private String resultSummary;
  private String categoryType;
  private String categoryName;
  private String question;
  private String spreadType;
  private LocalDateTime createdAt;
  private boolean bookmarked;
  private boolean commented;
  private Long cardId;

  public static ArchiveResponseDTO from(Reading r) {
    var cat = r.getReadingCategory();

    boolean hasComment =
        r.getComment() != null && !r.getComment().isBlank();

    // ✅ 대표 카드 1장: order/position이 가장 작은 카드
    ReadingPosition firstCard =
        (r.getReadingPosition() == null) ? null :
            r.getReadingPosition().stream()
                .min(Comparator.comparingInt(ReadingPosition::getPosition)) // 또는 getOrder()
                .orElse(null);

    Long cardId =
        firstCard == null || firstCard.getTarotCard() == null
            ? null
            : firstCard.getTarotCard().getId();

    return new ArchiveResponseDTO(
        r.getUuid(),
        r.getResultTitle(),
        r.getResultSummary(),
        cat != null ? cat.getTypeKr() : null,
        cat != null ? cat.getCategory() : null,
        r.getQuestion(),
        r.getSpreadType(),
        r.getCreatedAt(),
        r.getIsBookmarked(),
        hasComment,
        cardId
    );
  }
}
