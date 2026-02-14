package com.jungeun.tarotbackend.service;

import com.jungeun.tarotbackend.dto.request.reading.ReadingResultRequestDTO;
import com.jungeun.tarotbackend.dto.response.openai.AiReadingResponseDTO;

public interface OpenAiService {
  String buildUserMessage(ReadingResultRequestDTO request);
  String sanitizeJson(String raw);
  AiReadingResponseDTO generateReading(ReadingResultRequestDTO request);
}
