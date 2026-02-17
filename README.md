# Translation Service

Сервер для перевода текстов на основе LLM-модели **Ollama (translategemma)**.

## API

### POST /api/v1/translate

Перевод текста с одного языка на другой.

**Request:**
```json
{
  "text": "Hello World",
  "sourceLang": "en",
  "targetLang": "ru"
}
```

**Response:**
```json
{
  "translatedText": "Привет Мир",
  "model": "translategemma",
  "durationMs": 2345
}
```

**Тестовый запрос**
curl -X POST http://localhost:8080/api/v1/translate \
-H "Content-Type: application/json" \
-d '{"text":"Hello World","sourceLang":"en","targetLang":"ru"}'

### Нагрузочное тестирование (Bombardier)

Для тестирования нагрузки используются 2 файла с разным объёмом текста: 
- легковесный - payload.json
- тяжёлый - payload_hightload.json

Тестовые запуски:
```bash

# Load тест (5 подключений, 30 секунд)
bombardier -c 5 -d 30s -t 15s -b payload.json -H "Content-Type: application/json" \
  http://localhost:8080/api/v1/translate

# Stress тест (50 подключений, 60 секунд)
bombardier -c 50 -d 60s -t 15s -b payload_hightload.json -H "Content-Type: application/json" \
  http://localhost:8080/api/v1/translate
```
#### Результаты

Для нагрузочного теста:
```
Statistics        Avg      Stdev        Max
  Reqs/sec     15014.50    7190.98   32710.08
  Latency      331.49us     3.43ms   767.02ms
  HTTP codes:
    1xx - 0, 2xx - 0, 3xx - 0, 4xx - 449884, 5xx - 0
    others - 0
  Throughput:     5.64MB/s
```

Для стресс-теста:
```
Statistics        Avg      Stdev        Max
  Reqs/sec     14526.88    7650.06   42387.28
  Latency        3.45ms    10.48ms   702.68ms
  HTTP codes:
    1xx - 0, 2xx - 0, 3xx - 0, 4xx - 870129, 5xx - 0
    others - 0
  Throughput:     5.58MB/s

```



