package com.jungeun.tarotbackend.dto.response.auth;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.entity.user.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SignInResponseDTO {
  private Long id;
  private String username;
  private String name;
  private String role;
  private String token;
  private int expirationTime;

  public static ResponseEntity<ResponseDTO<SignInResponseDTO>> success(User user, String token) {
    SignInResponseDTO data = SignInResponseDTO.builder()
        .id(user.getId())
        .username(user.getUsername())
        .name(user.getName())
        .role(user.getRole().name())
        .token(token)
        .expirationTime(3600)
        .build();
    return ResponseDTO.success(data);
  }
}
