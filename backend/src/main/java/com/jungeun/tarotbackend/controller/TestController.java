package com.jungeun.tarotbackend.controller;

import com.jungeun.tarotbackend.config.OpenAiConfig;
import com.openai.client.OpenAIClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/test")
@Log4j2
public class TestController {

  private final OpenAIClient openAiClient;
  private final OpenAiConfig openAiConfig;

  @GetMapping("/openai")
  public String testOpenAi() {

    String model = openAiConfig.getModel();

    ResponseCreateParams params = ResponseCreateParams.builder()
        .model(model)
        .input("Say hello in Korean")
        .build();

    Response response = openAiClient.responses().create(params);
    String text = response.output()
        .get(0)                            // ResponseOutputItem
        .message().get()                   // Optional<Message> → Message
        .content().get(0)                  // List<Content> → 첫 번째
        .outputText().get()                // Optional<OutputText> → OutputText
        .text();                           // String

    log.info("response: ", response);
    log.info("response raw: {}", response);
    log.info("response text: {}", text);
    return response.toString();
  }
}