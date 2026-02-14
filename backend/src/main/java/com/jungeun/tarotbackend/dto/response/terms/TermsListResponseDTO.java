package com.jungeun.tarotbackend.dto.response.terms;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.entity.term.Terms;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TermsListResponseDTO {
    public List<TermsResponseDTO> termsList;

  // 엔티티 리스트 → DTO 리스트
  public static TermsListResponseDTO entityToDTOList(List<Terms> termsList) {
    List<TermsResponseDTO> dtoList = termsList.stream()
        .map(TermsResponseDTO::entityToDTO)
        .collect(Collectors.toList());

    return TermsListResponseDTO.builder()
        .termsList(dtoList)
        .build();
  }

  // 리스트 응답 성공 (엔티티 리스트로 바로 받는 버전)
  public static ResponseEntity<ResponseDTO<TermsListResponseDTO>> success(List<Terms> termsList) {
    TermsListResponseDTO dto = entityToDTOList(termsList);
    return ResponseDTO.success(dto);
  }
}