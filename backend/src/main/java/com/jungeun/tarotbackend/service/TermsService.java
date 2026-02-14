package com.jungeun.tarotbackend.service;

import com.jungeun.tarotbackend.dto.request.auth.SignInRequestDTO;
import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.auth.SignInResponseDTO;
import com.jungeun.tarotbackend.dto.response.terms.TermsListResponseDTO;
import com.jungeun.tarotbackend.dto.response.terms.TermsResponseDTO;
import com.jungeun.tarotbackend.entity.term.Terms;
import org.springframework.http.ResponseEntity;

public interface TermsService {
  ResponseEntity<ResponseDTO<TermsListResponseDTO>> termsList();
  ResponseEntity<ResponseDTO<TermsResponseDTO>> getTerms(Long id);
}
