-- ===================================================
-- Person Management Database Setup
-- Für MariaDB / MySQL
-- ===================================================

-- Datenbank erstellen (falls noch nicht vorhanden)
CREATE DATABASE IF NOT EXISTS persondb
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

-- Datenbank auswählen
USE persondb;

-- Falls Tabellen bereits existieren, löschen (nur für Development!)
-- DROP TABLE IF EXISTS persons;
-- DROP TABLE IF EXISTS addresses;

-- User erstellen (optional - für Production)
-- CREATE USER IF NOT EXISTS 'personapp'@'localhost' IDENTIFIED BY 'secret_password';
-- GRANT ALL PRIVILEGES ON persondb.* TO 'personapp'@'localhost';
-- FLUSH PRIVILEGES;

-- Tabellen werden automatisch von Hibernate erstellt!
-- Aber hier ist die Struktur zur Referenz:

/*
CREATE TABLE addresses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    street VARCHAR(255) NOT NULL,
    city VARCHAR(255) NOT NULL,
    zip_code VARCHAR(10) NOT NULL,
    country VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE persons (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    firstname VARCHAR(100) NOT NULL,
    lastname VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE,
    address_id BIGINT,
    FOREIGN KEY (address_id) REFERENCES addresses(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
*/

-- Test-Daten einfügen (optional)
-- INSERT INTO persons (firstname, lastname, email) VALUES
--     ('Max', 'Mustermann', 'max@example.com'),
--     ('Anna', 'Schmidt', 'anna@example.com'),
--     ('Peter', 'Müller', 'peter@example.com');

-- Erfolgsmeldung
SELECT 'Datenbank persondb erfolgreich eingerichtet!' AS Status;
