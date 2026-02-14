package com.jungeun.tarotbackend.dto.request.auth;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SignInRequestDTO {
  @NotEmpty
  private String username;
  @NotEmpty
  private String password;
}
