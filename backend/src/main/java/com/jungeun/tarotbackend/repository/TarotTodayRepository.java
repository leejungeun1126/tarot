package com.jungeun.tarotbackend.repository;

import com.jungeun.tarotbackend.entity.tarotcard.TarotCardToday;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarotTodayRepository extends JpaRepository<TarotCardToday, Long> {
  TarotCardToday findByTarotCardIdAndReverse(Long tarotCardId,Boolean reverse);
}