package com.jungeun.tarotbackend.service;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.terms.TermsListResponseDTO;
import com.jungeun.tarotbackend.dto.response.terms.TermsResponseDTO;
import com.jungeun.tarotbackend.entity.term.Terms;
import com.jungeun.tarotbackend.repository.TermsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Log4j2
@RequiredArgsConstructor
public class TermsServiceImpl implements TermsService {
  private final TermsRepository termsRepository;

  @Override
  public ResponseEntity<ResponseDTO<TermsListResponseDTO>> termsList() {
    try{
      List<Terms> termsList = termsRepository.findAllActive();
      if(termsList.isEmpty()){
        return ResponseDTO.validationFail();
      }
      return TermsListResponseDTO.success(termsList);
    }catch (Exception e){
      log.error("termsList 중 오류 발생", e);
      return ResponseDTO.databaseError();
    }
  }

  @Override
  public ResponseEntity<ResponseDTO<TermsResponseDTO>> getTerms(Long id) {
    try{
      Terms terms = termsRepository.findById(id).orElse(null);
      if (terms == null) return ResponseDTO.validationFail();
      return TermsResponseDTO.success(terms);

    } catch (Exception e) {
      log.error("getTerms 중 오류 발생", e);
      return ResponseDTO.databaseError();
    }
  }
}
