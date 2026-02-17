package ru.khkhlv.translator.dto;

import jakarta.validation.constraints.NotBlank;

public record TranslateRequest(
        @NotBlank String text,
        @NotBlank String sourceLang,
        @NotBlank String targetLang
) {}
