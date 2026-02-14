package com.jungeun.tarotbackend.controller;

import com.jungeun.tarotbackend.dto.request.auth.*;
import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.auth.*;
import com.jungeun.tarotbackend.security.UserPrincipal;
import com.jungeun.tarotbackend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@Log4j2
@RequiredArgsConstructor
public class AuthController {
  private final AuthService authService;

  @PostMapping("/id-check")
  public ResponseEntity<ResponseDTO<Void>> idCheck(@RequestBody @Valid IdCheckRequestDTO requestBody) {
    return authService.idCheck(requestBody);
  }

  @PostMapping("/email-certification")
  public ResponseEntity<ResponseDTO<Void>> emailCertification(@RequestBody @Valid EmailCertificationRequestDTO requestBody) {
    return authService.emailCertification(requestBody);
  }

  @PostMapping("/check-certification")
  public ResponseEntity<ResponseDTO<Void>> checkCertification(@RequestBody @Valid CheckCertificationRequestDTO requestBody) {
    return authService.checkCertification(requestBody);
  }

  @PostMapping("/sign-up")
  public ResponseEntity<ResponseDTO<Void>> signUp(@RequestBody @Valid SignUpRequestDTO requestBody) {
    return authService.signUp(requestBody);
  }

  @PostMapping("/sign-in")
  public ResponseEntity<ResponseDTO<SignInResponseDTO>> signIn(@RequestBody @Valid SignInRequestDTO requestBody) {
    return authService.signIn(requestBody);
  }

  @GetMapping("/me")
  public ResponseEntity<ResponseDTO<UserMeResponseDTO>> me( @AuthenticationPrincipal UserPrincipal principal) {
    if (principal == null) return ResponseDTO.authFail();
    UserMeResponseDTO dto = UserMeResponseDTO.from(principal.getUser());
    return ResponseDTO.success(dto);
  }
}
