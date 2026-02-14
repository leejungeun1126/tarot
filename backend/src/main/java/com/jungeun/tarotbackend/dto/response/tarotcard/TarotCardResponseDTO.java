package com.jungeun.tarotbackend.dto.response.tarotcard;


import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.entity.tarotcard.TarotCard;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TarotCardResponseDTO {
  private Long id;
  private String nameEn;
  private String nameKr;
  private String arcanaType;
  private int cardNumber;
  private String description;
  private String keyword;
  private String reverseKeyword;

  // 엔티티 → DTO 변환
  public static TarotCardResponseDTO entityToDTO(TarotCard tarotCard) {
    return TarotCardResponseDTO.builder()
        .id(tarotCard.getId())
        .nameEn(tarotCard.getNameEn())
        .nameKr(tarotCard.getNameKr())
        .arcanaType(tarotCard.getArcanaType())
        .cardNumber(tarotCard.getCardNumber())
        .description(tarotCard.getDescription())
        .keyword(tarotCard.getKeyword())
        .reverseKeyword(tarotCard.getReverseKeyword())
        .build();
  }

  public static ResponseEntity<ResponseDTO<TarotCardResponseDTO>> success(TarotCard tarotCard) {
    TarotCardResponseDTO dto = entityToDTO(tarotCard);
    return ResponseDTO.success(dto);
  }
}