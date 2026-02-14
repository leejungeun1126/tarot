package com.jungeun.tarotbackend.controller;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.auth.SignInResponseDTO;
import com.jungeun.tarotbackend.dto.response.terms.TermsListResponseDTO;
import com.jungeun.tarotbackend.dto.response.terms.TermsResponseDTO;
import com.jungeun.tarotbackend.service.TermsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/terms")
@RequiredArgsConstructor
@Log4j2
public class TermsController {
  private final TermsService termsService;

  @GetMapping("/terms-list")
  public ResponseEntity<ResponseDTO<TermsListResponseDTO>> termsList() {
      return termsService.termsList();
  }

  @GetMapping("/{termsId}")
  public ResponseEntity<ResponseDTO<TermsResponseDTO>> getTermsById(@PathVariable Long termsId){
      return termsService.getTerms(termsId);
  }
}
