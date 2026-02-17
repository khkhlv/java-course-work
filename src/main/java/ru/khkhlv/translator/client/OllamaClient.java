package ru.khkhlv.translator.client;

import ru.khkhlv.translator.config.OllamaProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import ru.khkhlv.translator.config.OllamaProperties;

import java.time.Duration;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class OllamaClient {

    private final WebClient webClient;
    private final OllamaProperties properties;

    public Mono<String> generateTranslation(String prompt) {
        var requestBody = Map.of(
                "model", properties.model(),
                "prompt", prompt,
                "stream", false
        );

        return webClient.post()
                .uri("/api/generate")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> (String) response.get("response"))
                .timeout(Duration.ofSeconds(properties.timeoutSec()));
    }
}