package com.jungeun.tarotbackend.dto.response.tarotcard;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.entity.tarotcard.TarotCard;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@Builder
public class TarotCardListResponseDTO {
  public List<TarotCardResponseDTO> tarotCardList;


  // 엔티티 리스트 → DTO 리스트
  public static TarotCardListResponseDTO entityToDTOList(List<TarotCard> tarotCardList) {
    List<TarotCardResponseDTO> dtoList = tarotCardList.stream()
        .map(TarotCardResponseDTO::entityToDTO)
        .collect(Collectors.toList());

    return TarotCardListResponseDTO.builder()
        .tarotCardList(dtoList)
        .build();
  }

  // 리스트 응답 성공 (엔티티 리스트로 바로 받는 버전)
  public static ResponseEntity<ResponseDTO<TarotCardListResponseDTO>> success(List<TarotCard> tarotCardList) {
    TarotCardListResponseDTO dto = entityToDTOList(tarotCardList);
    return ResponseDTO.success(dto);
  }
}