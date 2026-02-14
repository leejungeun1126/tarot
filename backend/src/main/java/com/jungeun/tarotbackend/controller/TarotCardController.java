package com.jungeun.tarotbackend.controller;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.tarotcard.TarotCardListResponseDTO;
import com.jungeun.tarotbackend.service.TarotCardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tarotcard")
@RequiredArgsConstructor
@Log4j2
public class TarotCardController {
    private final TarotCardService tarotCardService;

    @GetMapping("/tarotcard-list")
    public ResponseEntity<ResponseDTO<TarotCardListResponseDTO>> tarotCardList(){
      return tarotCardService.tarotCardList();
    }

}
