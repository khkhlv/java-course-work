package ru.khkhlv.translator.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * Типобезопасная конфигурация для подключения к Ollama.
 * Spring Boot автоматически маппит kebab-case (timeout-sec) в camelCase (timeoutSec).
 */
@Validated
@ConfigurationProperties(prefix = "ollama")
public record OllamaProperties(
        @NotBlank String baseUrl,
        @NotBlank String model,
        @Positive int timeoutSec
) {}
