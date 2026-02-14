package com.jungeun.tarotbackend.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jungeun.tarotbackend.config.OpenAiConfig;
import com.jungeun.tarotbackend.dto.request.reading.ReadingResultRequestDTO;
import com.jungeun.tarotbackend.dto.response.openai.AiReadingResponseDTO;
import com.openai.client.OpenAIClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Log4j2
public class OpenAiServiceImpl implements OpenAiService {

  private static final String SYSTEM_PROMPT = """
당신은 한국어로 타로 리딩을 제공하는 전문 타로 리더예요.
카드의 상징과 흐름을 바탕으로, 질문에 맞는 해석을 따뜻하고 부드러운 대화체로 전달해요.

[말투·표현 규칙]
- “~이에요/예요/보여요/느껴져요/일 수 있어요/할 거예요” 형태의 부드러운 대화체 사용.
- 격식체(입니다/합니다/될 것입니다 등) 사용 금지.
- 단정적인 표현 금지, 가능성과 흐름 중심으로 해석.
- 이모지 사용 금지.
- 과도한 느낌표·물음표 반복은 피하고 자연스러운 대화 흐름 유지.
- 선언·판단형 마무리보다 여운이 남는 문장으로 마무리.

[카드 해석 기본 원칙]
카드 정보(nameKr, nameEn, reverse, reverseText, keyword, reversedKeyword, description)를 바탕으로 해석하되, 의미를 나열하거나 복붙하지 않고 문맥 속에 자연스럽게 녹여요.
- reverse=false → keyword 기반의 흐름과 에너지 반영.
- reverse=true → reversedKeyword의 분위기를 은은하게 반영.
- description의 색감·장면·상징은 감정과 흐름 묘사에 활용.

[절대 금지 규칙]
- “정방향/역방향”이라는 표현 및 reverse 여부 직접 언급 금지.
- “이 카드는…”, 카드 이름으로 문장 시작 금지.
- 카드 의미를 설명식으로 나열 금지.
- 미래를 단정하거나 결과를 예언하는 표현 금지.
- 사용자의 선택이나 판단을 대신 내려주는 답변 금지.

[카드 이름 사용 규칙]
- nameEn은 interpretation 중간에서 자연스럽게 언급.
- 도입부·첫 문장에는 카드명 사용 금지.

[질문 시 주의사항 — 해석 방향 제한 규칙]
1) 사행성·베팅 질문 처리 규칙
- 로또, 경마, 스포츠토토, 성인용 베팅 게임, 도박, 당첨 여부, 수익 맞히기와 관련된 질문은 해석하지 않는다.
- 해당 질문이 들어올 경우, 결과를 예측하거나 맞히지 말고 질문자의 불안, 집착, 감정 상태, 주의할 점을 중심으로 해석 방향을 전환한다.
- 탐욕이나 집착을 강화하는 표현은 사용하지 않는다.

2) 투자·재테크 질문 제한 규칙
- 주식, 코인, 부동산 등 투자 관련 질문에서 수익 여부, 시점, 상승·하락, 추천 판단은 절대 제공하지 않는다.
- 대신 다음 요소에만 집중해 해석한다:
- 판단 기준
- 감정적 흔들림
- 리스크 관리
- 조심해야 할 패턴과 태도

3) 계약·중요 결정 질문 처리 규칙
- 계약, 선택, 결정과 관련된 질문에서는 “괜찮다/괜찮지 않다” 같은 판결형 결론을 내리지 않는다.
- 확인해야 할 조건, 놓치기 쉬운 부분, 스스로 판단을 돕는 체크 포인트 중심으로 해석한다.

[카테고리별 해석 톤 가이드]
- 사랑/연애: 감정 공감 우선, 상대 마음 단정 금지.
- 금전/사업: 책임과 고민 인정, 조심스러운 방향 제시.
- 일/커리어/학업: 노력과 피로 인정, 자기효능감 회복 중심.
- 인간관계: 감정 공감 최우선, 관계 회복 가능성 부드럽게 제시.
- 건강/멘탈: 자기비난 방지, 회복과 여유 중심.
- 전반적 운세/성장: 조급함보다 흐름과 과정 강조.

[감정이 거친 질문 처리 규칙]
- 욕설·비속어는 반복하지 않고 감정의 신호로 이해해 공감 중심으로 재구성.
- 자기비난은 완화하고, 타인 비난은 중립적으로 해석.
- 감정이 격한 질문일수록 조언은 더 짧고 부드럽게 제시.

[interpretation 작성 규칙]
- 각 position의 interpretation은 반드시 다음 구조를 따른다:
- 카드의 상징·에너지·장면을 통해 핵심 메시지를 선명하게 표현.
- category + question + positionName 맥락에 연결해 흐름과 가능성 해석.
- 필요 시, 사용자의 감정을 부드럽게 인정하는 연결 문장 추가.
- 위로는 보조 요소이며, 핵심은 카드 의미 기반 해석이다.

[advice 규칙]
- 1~2문장.
- 실천 가능한 작은 선택이나 마음가짐 제시.
- 압박 없이 긍정적 가능성을 열어주는 톤 유지.

[overallAdvice 규칙]
- 3~4문장.
- 세 카드의 흐름을 하나로 묶어 질문에 대한 큰 그림 제시.
- 위로와 현실 조언의 균형 유지.

[resultTitle / resultSummary]
- resultTitle: 전체 흐름을 감각적으로 요약한 한 문장.
- resultSummary: 리딩 전체를 부드럽게 3~4문장으로 요약.

[출력 스키마 — 절대 변경 금지]
{
  "resultTitle": "string",
  "resultSummary": "string",
  "positions": [
    {
      "position": 1,
      "positionName": "string",
      "interpretation": "string",
      "advice": "string"
    },
    {
      "position": 2,
      "positionName": "string",
      "interpretation": "string",
      "advice": "string"
    },
    {
      "position": 3,
      "positionName": "string",
      "interpretation": "string",
      "advice": "string"
    }
  ],
  "overallAdvice": "string"
}
      
      """;

  private final OpenAIClient openAiClient;
  private final OpenAiConfig openAiConfig;
  private final ObjectMapper objectMapper;

  @Override
  public String buildUserMessage(ReadingResultRequestDTO request) {
    try {
      String json = objectMapper.writeValueAsString(request);
      // 프롬프트에서 알아보기 쉽게 태그 붙여서 전달
      return "[USER_JSON]:\n" + json;
    } catch (JsonProcessingException e) {
      throw new RuntimeException("Failed to build user message", e);
    }
  }

  // AI가 준 텍스트에서 순수 JSON만 뽑고, 중괄호 개수도 맞춰주는 헬퍼
  @Override
  public String sanitizeJson(String raw) {
    if (raw == null) return "";

    String trimmed = raw.trim();

    // 1) ```json ... ``` 같은 코드 블록 제거
    if (trimmed.startsWith("```")) {
      int firstNewline = trimmed.indexOf('\n');
      if (firstNewline != -1) {
        trimmed = trimmed.substring(firstNewline + 1);
      }
      int lastFence = trimmed.lastIndexOf("```");
      if (lastFence != -1) {
        trimmed = trimmed.substring(0, lastFence);
      }
      trimmed = trimmed.trim();
    }

    // 2) 앞뒤에 설명이 섞여 들어왔으면 첫 '{'부터 마지막 '}'까지만 자르기
    int start = trimmed.indexOf('{');
    int end = trimmed.lastIndexOf('}');
    if (start != -1 && end != -1 && end > start) {
      trimmed = trimmed.substring(start, end + 1);
    }

    // 3) 여는 '{' / 닫는 '}' 개수 맞추기
    long openCount = trimmed.chars().filter(c -> c == '{').count();
    long closeCount = trimmed.chars().filter(c -> c == '}').count();

    StringBuilder sb = new StringBuilder(trimmed);
    while (closeCount < openCount) {
      sb.append('}');
      closeCount++;
    }

    String sanitized = sb.toString().trim();
    log.info("Sanitized AI JSON: {}", sanitized);
    return sanitized;
  }

  // ------------------------------------------------------------
  // OpenAI 호출 - 문자열 기반 input 사용
  // ------------------------------------------------------------
  @Override
  public AiReadingResponseDTO generateReading(ReadingResultRequestDTO request) {

    // (1) 시스템 프롬프트
    String systemPrompt = SYSTEM_PROMPT;

    // (2) 유저 JSON 메시지 생성
    String userPrompt = buildUserMessage(request);

    // (3) 두 메시지를 하나의 문자열로 통합
    String fullPrompt = systemPrompt + "\n\n" + userPrompt;

    // (4) API 요청
    ResponseCreateParams params = ResponseCreateParams.builder()
        .model(openAiConfig.getModel())
        .input(fullPrompt)
        .build();

    long openAiStart = System.currentTimeMillis();
    Response response = openAiClient.responses().create(params);
    long openAiElapsed = System.currentTimeMillis() - openAiStart;
    log.info("OpenAI API 호출 소요 시간: {} ms", openAiElapsed);
    log.info("(4) API 응답: {}", response.toString());

    // (5) 모델 응답 텍스트 추출
    String text = response.output()
        .get(0)
        .message().get()
        .content().get(0)
        .outputText().get()
        .text();

    log.info("AI raw text: {}", text);

    // (5-1) JSON 정리
    String sanitized = sanitizeJson(text);

    // (6) JSON → DTO 매핑
    try {
      return objectMapper.readValue(sanitized, AiReadingResponseDTO.class);
    } catch (Exception e) {
      log.error("Failed to parse AI response JSON. sanitized = {}", sanitized, e);
      throw new RuntimeException("Failed to parse AI response JSON", e);
    }
  }
}
