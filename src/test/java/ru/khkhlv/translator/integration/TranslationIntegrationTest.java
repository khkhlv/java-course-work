package ru.khkhlv.translator.integration;


import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo;
import com.github.tomakehurst.wiremock.junit5.WireMockTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.context.ActiveProfiles;
import ru.khkhlv.translator.dto.TranslateRequest;
import ru.khkhlv.translator.dto.TranslateResponse;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@WireMockTest(httpPort = 0) // 0 = случайный свободный порт
@ActiveProfiles("test")
class TranslationIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private WireMockRuntimeInfo wmRuntimeInfo;

    private String baseUrl;

    @BeforeEach
    void setUp(WireMockRuntimeInfo wmRuntimeInfo) {
        this.baseUrl = "http://localhost:" + wmRuntimeInfo.getHttpPort();
        WireMock.configureFor("localhost", wmRuntimeInfo.getHttpPort());

        // Сброс моков перед каждым тестом
        WireMock.resetAllScenarios();
    }

    @Test
    @DisplayName("Интеграционный тест: Успешный перевод")
    void shouldReturnTranslationWhenOllamaResponds() {
        // 1. Эмуляция ответа Ollama (Stubbing)
        stubFor(post(urlEqualTo("/api/generate"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                    {
                        "model": "translategemma",
                        "response": "Привет Мир",
                        "done": true
                    }
                    """)));

        // 2. Реальный HTTP запрос к нашему приложению
        TranslateRequest request = new TranslateRequest("Hello World", "en", "ru");
        ResponseEntity<TranslateResponse> response = restTemplate.postForEntity(
                "/api/v1/translate",
                request,
                TranslateResponse.class
        );

        // 3. Проверка ответа
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().translatedText()).isEqualTo("Привет Мир");

        // 4. Проверка что запрос к Ollama действительно был отправлен
        verify(postRequestedFor(urlEqualTo("/api/generate")));
    }

    @Test
    @DisplayName("Интеграционный тест: Обработка ошибки 500 от Ollama")
    void shouldHandleOllamaError() {
        // Эмуляция падения Ollama
        stubFor(post(urlEqualTo("/api/generate"))
                .willReturn(aResponse()
                        .withStatus(500)
                        .withBody("Internal Model Error")));

        TranslateRequest request = new TranslateRequest("Hello", "en", "ru");

        // Ожидаем 500 от нашего сервиса, так как он проксирует ошибку
        ResponseEntity<TranslateResponse> response = restTemplate.postForEntity(
                "/api/v1/translate",
                request,
                TranslateResponse.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
