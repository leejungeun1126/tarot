package com.jungeun.tarotbackend.dto.request.auth;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class SignUpRequestDTO {
  @NotEmpty
  private String username;

  @NotEmpty
  private String certificationNum;

  @Pattern(
      regexp = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=])[A-Za-z\\d!@#$%^&*()_+\\-=]{8,20}$",
      message = "비밀번호는 영문, 숫자, 특수문자 포함 8~20자로 입력해주세요."
  )  private String password;

  @NotEmpty
  private String name;
  private String provider;
  private String providerId;

  List<String> agreedTermIds;
}
