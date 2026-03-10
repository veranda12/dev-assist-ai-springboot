package com.one.devassists_ai.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.openai.models.responses.ResponseCreateParams;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class OpenAiService {
    @Value("${ai.gemini.api-key}")
    private String apiKey;

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://generativelanguage.googleapis.com")
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .build();

    ResponseCreateParams params = ResponseCreateParams.builder()
            .input("Say this is a test")
            .model("gpt-5.4")
            .build();

    @Retryable(
            value = WebClientResponseException.TooManyRequests.class,
            maxAttempts = 3,
            backoff = @Backoff(delay = 60000, multiplier = 2)
    )
    public String getChatCompletion(String usrMessage) {
        Map<String, Object> body = Map.of(
                "model", "gpt-5.4",
                "messages", List.of(
                        Map.of("role", "user", "content", usrMessage)
                ));

        return webClient.post()
                .uri("/v1/chat/completions")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .map(json -> json
                        .get("choices").get(0)
                        .get("message")
                        .get("content")
                        .asText()
                )
                .block();
    }
}
