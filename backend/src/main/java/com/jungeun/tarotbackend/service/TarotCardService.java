package com.jungeun.tarotbackend.service;


import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.tarotcard.TarotCardListResponseDTO;
import com.jungeun.tarotbackend.dto.response.tarotcard.TarotCardResponseDTO;
import org.springframework.http.ResponseEntity;

public interface TarotCardService {
  ResponseEntity<ResponseDTO<TarotCardListResponseDTO>> tarotCardList();
  ResponseEntity<ResponseDTO<TarotCardResponseDTO>> getTarotCard(Long id);
}
