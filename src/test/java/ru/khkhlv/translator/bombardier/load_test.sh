bombardier -c 5 -d 30s -H "Content-Type: application/json" -b payload.json http://localhost:8080/api/v1/translate
#bombardier -c 50 -d 60s -t 15s -b payload_hightload.json -H "Content-Type: application/json" \
#  http://localhost:8080/api/v1/translate