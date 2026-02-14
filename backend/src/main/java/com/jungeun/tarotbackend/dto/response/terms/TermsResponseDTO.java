package com.jungeun.tarotbackend.dto.response.terms;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.auth.SignInResponseDTO;
import com.jungeun.tarotbackend.entity.term.Terms;
import com.jungeun.tarotbackend.entity.user.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TermsResponseDTO {
    private Long id;
    private String termsType;
    private String title;
    private String content;
    private boolean isRequired;
    private int sortOrder;
    private String version;
    private LocalDateTime createdAt;


  // 엔티티 → DTO 변환
  public static TermsResponseDTO entityToDTO(Terms terms) {
    return TermsResponseDTO.builder()
        .id(terms.getId())
        .termsType(terms.getTermsType().toString())
        .title(terms.getTitle())
        .content(terms.getContent())
        .isRequired(terms.isRequired())
        .sortOrder(terms.getSortOrder())
        .version(terms.getVersion())
        .createdAt(terms.getCreatedAt())
        .build();
  }

  public static ResponseEntity<ResponseDTO<TermsResponseDTO>> success(Terms terms) {
    TermsResponseDTO dto = entityToDTO(terms);
    return ResponseDTO.success(dto);
  }
}
