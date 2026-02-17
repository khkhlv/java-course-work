package ru.khkhlv.translator.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;

@Configuration
@RequiredArgsConstructor
public class WebClientConfig {

    private final OllamaProperties ollamaProperties;

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(ollamaProperties.baseUrl())
                .codecs(configurer -> configurer
                        .defaultCodecs()
                        .maxInMemorySize(16 * 1024 * 1024)) // Лимит на размер ответа (16MB)
                .build();
    }
}
