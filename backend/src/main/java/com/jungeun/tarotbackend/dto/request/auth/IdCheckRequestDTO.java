package com.jungeun.tarotbackend.dto.request.auth;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;

@Getter
public class IdCheckRequestDTO {
  @NotEmpty
  private String username;
}
