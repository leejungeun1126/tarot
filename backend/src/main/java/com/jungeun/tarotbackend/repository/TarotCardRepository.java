package com.jungeun.tarotbackend.repository;

import com.jungeun.tarotbackend.entity.tarotcard.TarotCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TarotCardRepository extends JpaRepository<TarotCard, Long> {
  @Query("SELECT t FROM TarotCard t ORDER BY t.id ASC")
  List<TarotCard> findAllOrderByIdAsc();
}
