package com.jungeun.tarotbackend.service;


import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.archive.ArchiveResponseDTO;
import com.jungeun.tarotbackend.repository.ReadingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
public class ArchiveServiceImpl implements ArchiveService {
  private final ReadingRepository readingRepository;


  @Override
  public ResponseEntity<ResponseDTO<List<String>>> getReadingDates(Long userId, LocalDate from, LocalDate to) {
    LocalDateTime fromDt = from.atStartOfDay();
    LocalDateTime toPlusOne = to.plusDays(1).atStartOfDay();

    List<String> readingDates = readingRepository.findDistinctReadingDates(userId, fromDt, toPlusOne).stream()
        .map(d -> d.toLocalDate().toString()) // "yyyy-MM-dd"
        .toList();

    return ResponseDTO.success(readingDates);
  }

  @Override
  public ResponseEntity<ResponseDTO<Page<ArchiveResponseDTO>>> getReadingsByDate(Long userId, LocalDate date, Pageable pageable) {
    LocalDateTime start = date.atStartOfDay();
    LocalDateTime end = date.plusDays(1).atStartOfDay();
    Page<ArchiveResponseDTO> response = readingRepository
        .findByUserIdAndCreatedAtBetweenOrderByCreatedAtDesc(userId, start, end, pageable)
        .map(ArchiveResponseDTO::from);
    return ResponseDTO.success(response);
  }

}
