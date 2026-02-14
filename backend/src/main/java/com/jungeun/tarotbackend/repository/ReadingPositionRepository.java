package com.jungeun.tarotbackend.repository;

import com.jungeun.tarotbackend.entity.reading.ReadingPosition;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReadingPositionRepository extends JpaRepository<ReadingPosition, Long> {
  List<ReadingPosition> findAllByReadingId(Long readingId);
}
