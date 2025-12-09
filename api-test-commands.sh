#!/bin/bash
# ===================================================
# Person Management API - Test Commands
# ===================================================

BASE_URL="http://localhost:8080/api/persons"

echo "=========================================="
echo "Person Management API - Tests"
echo "=========================================="
echo ""

# 1. Test: GET - Alle Personen abrufen
echo "1. GET /api/persons - Alle Personen abrufen"
curl -X GET ${BASE_URL}
echo -e "\n"

# 2. Test: POST - Person erstellen
echo "2. POST /api/persons - Person erstellen"
curl -X POST ${BASE_URL} \
  -H "Content-Type: application/json" \
  -d '{
    "firstname": "Max",
    "lastname": "Mustermann",
    "email": "max@example.com"
  }'
echo -e "\n"

# 3. Test: POST - Person mit Adresse erstellen
echo "3. POST /api/persons - Person mit Adresse erstellen"
curl -X POST ${BASE_URL} \
  -H "Content-Type: application/json" \
  -d '{
    "firstname": "Anna",
    "lastname": "Schmidt",
    "email": "anna@example.com",
    "address": {
      "street": "Hauptstraße 123",
      "city": "Berlin",
      "zipCode": "10115",
      "country": "Deutschland"
    }
  }'
echo -e "\n"

# 4. Test: GET - Person by ID
echo "4. GET /api/persons/1 - Person by ID abrufen"
curl -X GET ${BASE_URL}/1
echo -e "\n"

# 5. Test: PUT - Person aktualisieren
echo "5. PUT /api/persons/1 - Person aktualisieren"
curl -X PUT ${BASE_URL}/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstname": "Maximilian",
    "lastname": "Mustermann",
    "email": "maximilian@example.com"
  }'
echo -e "\n"

# 6. Test: GET - Alle Personen nach Updates
echo "6. GET /api/persons - Alle Personen nach Updates"
curl -X GET ${BASE_URL}
echo -e "\n"

# 7. Test: DELETE - Person löschen
echo "7. DELETE /api/persons/1 - Person löschen"
curl -X DELETE ${BASE_URL}/1
echo -e "\n"

# 8. Test: GET - Prüfen ob gelöscht
echo "8. GET /api/persons - Prüfen ob Person gelöscht wurde"
curl -X GET ${BASE_URL}
echo -e "\n"

# 9. Test: Validation - Leerer Vorname (sollte 400 geben)
echo "9. POST /api/persons - Validation Test (sollte 400 Bad Request geben)"
curl -X POST ${BASE_URL} \
  -H "Content-Type: application/json" \
  -d '{
    "firstname": "",
    "lastname": "Test",
    "email": "test@example.com"
  }'
echo -e "\n"

echo "=========================================="
echo "Tests abgeschlossen!"
echo "=========================================="
