package com.jungeun.tarotbackend.dto.response.reading;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.entity.reading.Reading;
import com.jungeun.tarotbackend.entity.reading.ReadingPosition;
import com.jungeun.tarotbackend.entity.tarotcard.TarotCard;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadingResultResponseDTO {
  private Long readingId;
  private String uuid;

  private Long categoryId;
  private String categoryType;
  private String categoryName;
  private String questionText;
  private Integer spreadCount;
  private String spreadType;

  private String resultTitle;
  private String resultSummary;
  private List<ResultPositionDTO> positions;
  private String overallAdvice;
  private String comment;

  private Boolean isOwner;
  private Boolean isBookmarked;

  private LocalDateTime createdAt;

  public static ResponseEntity<ResponseDTO<ReadingResultResponseDTO>> success(Reading reading, List<ReadingPosition> positionList, boolean isOwner) {
    List<ResultPositionDTO> positions = positionList.stream().map(rp -> {
      TarotCard c = rp.getTarotCard();
      return ResultPositionDTO.builder()
          .tarotCardId(c != null ? c.getId() : null)
          .arcanaType(c != null && c.getArcanaType() != null ? c.getArcanaType().toString() : null)
          .nameEn(c != null ? c.getNameEn() : null)
          .nameKr(c != null ? c.getNameKr() : null)
          .cardNumber(c != null ? c.getCardNumber() : null)
          .isReversed(rp.getIsReversed())
          .position(rp.getPosition())
          .positionName(rp.getPositionName())
          .positionResult(rp.getPositionResult())
          .positionAdvice(rp.getPositionAdvice())
          .build();
    }).toList();

    ReadingResultResponseDTO responseBody = ReadingResultResponseDTO.builder()
        .uuid(reading.getUuid())
        .readingId(isOwner ? reading.getId() : null)
        .categoryId(reading.getReadingCategory() == null ? null : reading.getReadingCategory().getId())
        .categoryType(reading.getReadingCategory() == null ? null : reading.getReadingCategory().getTypeKr())
        .categoryName(reading.getReadingCategory() == null ? null : reading.getReadingCategory().getCategory())
        .questionText(reading.getQuestion())
        .spreadCount(reading.getSpreadCount())
        .spreadType(reading.getSpreadType())
        .resultTitle(reading.getResultTitle())
        .resultSummary(reading.getResultSummary())
        .positions(positions)
        .overallAdvice(reading.getOverallAdvice())
        .createdAt(reading.getCreatedAt())
        .isOwner(isOwner)
        .comment(isOwner ? reading.getComment() : null)
        .isBookmarked(reading.getIsBookmarked())
        .build();

    return ResponseDTO.success(responseBody);
  }

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  @Builder
  public static class ResultPositionDTO {
    private Long tarotCardId;
    private String arcanaType;
    private String nameEn;
    private String nameKr;
    private Integer cardNumber;
    private Boolean isReversed;
    private Integer position;
    private String positionName;
    private String positionResult;
    private String positionAdvice;
  }
}