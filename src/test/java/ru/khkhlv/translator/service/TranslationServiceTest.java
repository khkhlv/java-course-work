package ru.khkhlv.translator.service;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import ru.khkhlv.translator.client.OllamaClient;
import ru.khkhlv.translator.dto.TranslateRequest;
import ru.khkhlv.translator.dto.TranslateResponse;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TranslationServiceTest {

    @Mock
    private OllamaClient ollamaClient;

    @InjectMocks
    private TranslationService translationService;

    private TranslateRequest request;

    @BeforeEach
    void setUp() {
        request = new TranslateRequest("Hello World", "en", "ru");
    }

    @Test
    @DisplayName("Должен успешно перевести текст")
    void shouldTranslateTextSuccessfully() {
        // Arrange: Настраиваем поведение мока
        when(ollamaClient.generateTranslation(anyString()))
                .thenReturn(Mono.just("Привет Мир"));

        // Act: Вызываем метод
        TranslateResponse response = translationService.translate(request);

        // Assert: Проверяем результат
        assertThat(response).isNotNull();
        assertThat(response.translatedText()).isEqualTo("Привет Мир");
        assertThat(response.model()).isEqualTo("translategemma");
        assertThat(response.durationMs()).isGreaterThan(0);
    }

    @Test
    @DisplayName("Должен обработать пустой ответ от модели")
    void shouldHandleEmptyResponse() {
        when(ollamaClient.generateTranslation(anyString()))
                .thenReturn(Mono.just(""));

        TranslateResponse response = translationService.translate(request);

        assertThat(response.translatedText()).isEmpty();
    }
}