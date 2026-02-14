package com.jungeun.tarotbackend.service;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.tarotcard.TarotCardListResponseDTO;
import com.jungeun.tarotbackend.dto.response.tarotcard.TarotCardResponseDTO;
import com.jungeun.tarotbackend.entity.tarotcard.TarotCard;
import com.jungeun.tarotbackend.repository.ReadingRepository;
import com.jungeun.tarotbackend.repository.TarotCardRepository;
import com.jungeun.tarotbackend.repository.TarotTodayRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Log4j2
@RequiredArgsConstructor
public class TarotCardServiceImpl implements TarotCardService {

  private final TarotCardRepository tarotCardRepository;
  private final TarotTodayRepository tarotTodayRepository;
  private final ReadingRepository readingRepository;

  @Override
  public ResponseEntity<ResponseDTO<TarotCardListResponseDTO>> tarotCardList() {
    try {
      List<TarotCard> tarotCardList = tarotCardRepository.findAllOrderByIdAsc();
      return TarotCardListResponseDTO.success(tarotCardList);
    } catch (Exception e) {
      log.error("타로 카드 리스트 조회 중 오류 발생", e);
      return ResponseDTO.databaseError();
    }
  }

  @Override
  public ResponseEntity<ResponseDTO<TarotCardResponseDTO>> getTarotCard(Long id) {
    try {
      TarotCard tarotCard = tarotCardRepository.findById(id).orElse(null);

      if (tarotCard == null) {
        return ResponseDTO.validationFail();
      }

      return TarotCardResponseDTO.success(tarotCard);

    } catch (Exception e) {
      log.error("타로 카드 단건 조회 중 오류 발생, id={}", id, e);
      return ResponseDTO.databaseError();
    }
  }
}
