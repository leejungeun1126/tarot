package com.jungeun.tarotbackend.dto.response.auth;

import com.jungeun.tarotbackend.entity.user.Role;
import com.jungeun.tarotbackend.entity.user.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserMeResponseDTO {
  private Long id;
  private String username;
  private String name;
  private Role role;
  private String provider;

  public static UserMeResponseDTO from(User user) {
    return UserMeResponseDTO.builder()
        .id(user.getId())
        .username(user.getUsername())
        .name(user.getName())
        .role(user.getRole())
        .provider(user.getProvider())
        .build();
  }
}
