package ru.khkhlv.translator.dto;

public record TranslateResponse(
        String translatedText,
        String model,
        long durationMs
) {}