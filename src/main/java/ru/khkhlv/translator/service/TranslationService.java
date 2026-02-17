package ru.khkhlv.translator.service;


import ru.khkhlv.translator.client.OllamaClient;
import ru.khkhlv.translator.dto.TranslateRequest;
import ru.khkhlv.translator.dto.TranslateResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class TranslationService {

    private final OllamaClient ollamaClient;

    public TranslateResponse translate(TranslateRequest request) {
        long start = System.currentTimeMillis();

        String prompt = String.format(
                "Translate the following text from %s to %s. Output ONLY the translated text, no explanations:\n%s",
                request.sourceLang(),
                request.targetLang(),
                request.text()
        );

        String translatedText = ollamaClient.generateTranslation(prompt).block(); // Блокируем для простоты контроллера

        long duration = System.currentTimeMillis() - start;
        log.info("Translation completed in {} ms", duration);

        return new TranslateResponse(translatedText, "translategemma", duration);
    }
}
