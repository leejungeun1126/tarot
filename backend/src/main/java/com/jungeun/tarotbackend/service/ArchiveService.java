package com.jungeun.tarotbackend.service;

import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.archive.ArchiveResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

public interface ArchiveService {
  // 날짜별 출력
  ResponseEntity<ResponseDTO<List<String>>> getReadingDates(Long userId, LocalDate from, LocalDate to);

  ResponseEntity<ResponseDTO<Page<ArchiveResponseDTO>>> getReadingsByDate(Long userId, LocalDate date, Pageable pageable);

}
