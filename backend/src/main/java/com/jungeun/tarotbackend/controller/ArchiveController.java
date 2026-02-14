package com.jungeun.tarotbackend.controller;


import com.jungeun.tarotbackend.dto.response.ResponseDTO;
import com.jungeun.tarotbackend.dto.response.archive.ArchiveResponseDTO;
import com.jungeun.tarotbackend.security.UserPrincipal;
import com.jungeun.tarotbackend.service.ArchiveService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/archive")
@Log4j2
@RequiredArgsConstructor
public class ArchiveController {
  private final ArchiveService archiveService;

  // 달력용
  @GetMapping("/dates")
  public ResponseEntity<ResponseDTO<List<String>>> getReadingDates(
      @AuthenticationPrincipal UserPrincipal principal,
      @RequestParam LocalDate from,
      @RequestParam LocalDate to
  ) {
    Long userId = principal.getUser().getId();
    return archiveService.getReadingDates(userId, from, to);
  }

  // 특정 날짜 목록
  @GetMapping
  public ResponseEntity<ResponseDTO<Page<ArchiveResponseDTO>>> getReadingsByDate(
      @AuthenticationPrincipal UserPrincipal principal,
      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
      @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable
  ) {
    Long userId = principal.getUser().getId();
    return archiveService.getReadingsByDate(userId, date, pageable);
  }
}
