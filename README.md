# Tag 2 - Spring Boot Aufbau - JPA Basics

![Java](https://img.shields.io/badge/Java-17-orange.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)
![License](https://img.shields.io/badge/License-MIT-blue.svg)

Eine Demo-Anwendung für **Spring Data JPA** - entwickelt für den Spring Boot Aufbau-Kurs (Tag 2) bei Java Fleet Systems Consulting.

**Lernziele:**
- ✅ Spring Data JPA Basics verstehen
- ✅ Entities und Repositories erstellen
- ✅ Service-Layer Pattern anwenden
- ✅ REST APIs mit CRUD-Operationen bauen
- ✅ H2 und MariaDB als Datenbanken nutzen
- ✅ Transaction Management mit @Transactional

---

## 📋 Inhaltsverzeichnis

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Voraussetzungen](#voraussetzungen)
- [Installation](#installation)
- [Konfiguration](#konfiguration)
- [API Endpunkte](#api-endpunkte)
- [Testing](#testing)
- [Troubleshooting](#troubleshooting)
- [Lizenz](#lizenz)

---

## ✨ Features

- **CRUD REST API** für Tag 2 - JPA Basics
- **Zwei Datenbank-Profile**: H2 (In-Memory) und MariaDB
- **JPA Entities** mit Bean Validation
- **Service-Layer** mit Transaction Management
- **OneToOne Relationship** zwischen Person und Address
- **Automatische Tabellenerstellung** via Hibernate
- **Connection Pooling** mit HikariCP
- **SQL Logging** für Learning-Zwecke

---

## 🛠️ Tech Stack

**Backend:**
- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- Hibernate
- Bean Validation

**Datenbanken:**
- H2 Database (In-Memory)
- MariaDB / MySQL

**Build Tool:**
- Maven

---

## 📦 Voraussetzungen

**Minimum:**
- Java JDK 17 oder höher
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse, VS Code)

**Optional (für MariaDB):**
- MariaDB / MySQL installiert
- XAMPP (enthält MariaDB)
- Docker (für MariaDB Container)

---

## 🚀 Installation

### 1. Repository klonen

```bash
git clone https://github.com/yourusername/tag2-spring-boot-aufbau-jpa-basics.git
cd tag2-spring-boot-aufbau-jpa-basics
```

### 2. Dependencies installieren

```bash
mvn clean install
```

### 3. Anwendung starten (mit H2)

```bash
mvn spring-boot:run
```

Die Anwendung läuft jetzt auf: **http://localhost:8080**

---

## ⚙️ Konfiguration

### Profile wechseln

**H2 In-Memory (Standard):**
```properties
# application.properties
spring.profiles.active=h2
```

**MariaDB:**
```properties
# application.properties
spring.profiles.active=mysql
```

### MariaDB Setup

#### Option 1: XAMPP

1. XAMPP installieren: https://www.apachefriends.org/
2. MySQL starten (das ist MariaDB!)
3. Datenbank erstellen:

```bash
mysql -u root -p
CREATE DATABASE persondb;
EXIT;
```

#### Option 2: Docker

```bash
docker run -d \
  --name mariadb-dev \
  -p 3306:3306 \
  -e MYSQL_ROOT_PASSWORD=secret \
  -e MYSQL_DATABASE=persondb \
  mariadb:latest
```

#### Option 3: Lokale Installation (Linux)

```bash
sudo apt-get install mariadb-server
sudo systemctl start mariadb

sudo mysql
CREATE DATABASE persondb;
EXIT;
```

### MariaDB Credentials anpassen

Datei: `src/main/resources/application-mysql.properties`

```properties
spring.datasource.username=root
spring.datasource.password=dein-passwort
```

---

## 📡 API Endpunkte

### Base URL: `http://localhost:8080/api/persons`

| Methode | Endpunkt | Beschreibung |
|---------|----------|--------------|
| GET | `/api/persons` | Alle Personen abrufen |
| GET | `/api/persons/{id}` | Person by ID abrufen |
| POST | `/api/persons` | Neue Person erstellen |
| PUT | `/api/persons/{id}` | Person aktualisieren |
| DELETE | `/api/persons/{id}` | Person löschen |

---

### Beispiele

#### Person erstellen (POST)

```bash
curl -X POST http://localhost:8080/api/persons \
  -H "Content-Type: application/json" \
  -d '{
    "firstname": "Max",
    "lastname": "Mustermann",
    "email": "max@example.com"
  }'
```

**Response:**
```json
{
  "id": 1,
  "firstname": "Max",
  "lastname": "Mustermann",
  "email": "max@example.com",
  "address": null
}
```

---

#### Person mit Adresse erstellen (POST)

```bash
curl -X POST http://localhost:8080/api/persons \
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
```

---

#### Alle Personen abrufen (GET)

```bash
curl http://localhost:8080/api/persons
```

---

#### Person by ID abrufen (GET)

```bash
curl http://localhost:8080/api/persons/1
```

---

#### Person aktualisieren (PUT)

```bash
curl -X PUT http://localhost:8080/api/persons/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstname": "Maximilian",
    "lastname": "Mustermann",
    "email": "maximilian@example.com"
  }'
```

---

#### Person löschen (DELETE)

```bash
curl -X DELETE http://localhost:8080/api/persons/1
```

---

## 🧪 Testing

### Mit Postman

1. Postman installieren: https://www.postman.com/
2. Collection importieren (falls vorhanden)
3. Base URL setzen: `http://localhost:8080/api/persons`
4. Endpunkte testen!

### Mit cURL

Alle Beispiel-Befehle findest du in der Datei: **`api-test-commands.sh`**

```bash
chmod +x api-test-commands.sh
./api-test-commands.sh
```

### H2 Console (bei H2-Profil)

1. Browser öffnen: http://localhost:8080/h2-console
2. JDBC URL: `jdbc:h2:mem:persondb`
3. Username: `sa`
4. Password: (leer lassen)
5. Connect klicken
6. SQL-Abfragen testen:

```sql
SELECT * FROM persons;
SELECT * FROM addresses;
```

---

## 🐛 Troubleshooting

### Problem: App startet nicht - Datenbank-Verbindung fehlgeschlagen

**Symptom:**
```
Error creating bean with name 'dataSource'
```

**Lösung:**
- Prüfe ob MariaDB läuft (`docker ps` oder XAMPP Control Panel)
- Prüfe Username/Password in `application-mysql.properties`
- Prüfe ob Datenbank `persondb` existiert: `SHOW DATABASES;`

---

### Problem: Tabelle existiert nicht

**Symptom:**
```
Table 'persondb.persons' doesn't exist
```

**Lösung:**
- Prüfe `ddl-auto` in properties - sollte `create-drop` (H2) oder `update` (MariaDB) sein
- Bei MariaDB: Prüfe ob die Tabellen erstellt wurden mit `SHOW TABLES;`

---

### Problem: Validation funktioniert nicht

**Symptom:** POST mit leerem firstname gibt 200 OK statt 400 Bad Request

**Lösung:**
- Ist `@Valid` im Controller beim `@RequestBody`?
- Ist die `spring-boot-starter-validation` Dependency in pom.xml?

---

### Problem: Port 8080 bereits belegt

**Symptom:**
```
Web server failed to start. Port 8080 was already in use.
```

**Lösung:**

Option 1: Port ändern in `application.properties`:
```properties
server.port=8081
```

Option 2: Prozess auf Port 8080 killen (Linux/Mac):
```bash
lsof -i :8080
kill -9 <PID>
```

---

## 📁 Projektstruktur

```
tag2-spring-boot-aufbau-jpa-basics/
├── src/
│   ├── main/
│   │   ├── java/com/javafleet/personmanagement/
│   │   │   ├── PersonManagementApplication.java
│   │   │   ├── controller/
│   │   │   │   └── PersonController.java
│   │   │   ├── service/
│   │   │   │   └── PersonService.java
│   │   │   ├── repository/
│   │   │   │   └── PersonRepository.java
│   │   │   └── model/
│   │   │       ├── Person.java
│   │   │       └── Address.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-h2.properties
│   │       └── application-mysql.properties
│   └── test/ (Tests hier erstellen)
├── pom.xml
├── README.md
├── api-test-commands.sh
├── setup-database.sql
└── .gitignore
```

---

## 🎓 Lernressourcen

**Dieses Projekt gehört zum Spring Boot Aufbau-Kurs:**
- 📝 **Blog-Artikel:** [Tag 2: Spring Data JPA Basics](https://java-developer.online)
- 🎥 **Video-Tutorial:** Coming soon!
- 💬 **Community:** [Java Fleet Forum](https://forum.java-developer.online)

**Weiterführend:**
- [Spring Data JPA Documentation](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [Hibernate Documentation](https://hibernate.org/orm/documentation/)
- [Baeldung JPA Tutorials](https://www.baeldung.com/learn-jpa-hibernate)

---

## 📝 Lizenz

MIT License - siehe [LICENSE](LICENSE) Datei

---

## 👥 Autor

**Elyndra Valen** - Senior Entwicklerin @ Java Fleet Systems Consulting

- Website: [java-developer.online](https://java-developer.online)
- Email: elyndra.valen@java-developer.online

---

## 🙏 Danksagungen

- **Franz-Martin** - für die Kurs-Konzeption
- **Nova Chen** - für das Beta-Testing
- **Code Sentinel** - für Security-Reviews

---

**Happy Coding! 💙**

*"Persistierung ist nicht optional - es ist fundamental!" - Elyndra Valen*
