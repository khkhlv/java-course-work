package ru.khkhlv.translator.controller;

import ru.khkhlv.translator.dto.TranslateRequest;
import ru.khkhlv.translator.dto.TranslateResponse;
import ru.khkhlv.translator.service.TranslationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/translate")
@RequiredArgsConstructor
public class TranslationController {

    private final TranslationService service;

    @PostMapping
    public ResponseEntity<TranslateResponse> translate(@Valid @RequestBody TranslateRequest request) {
        return ResponseEntity.ok(service.translate(request));
    }
}
