CREATE DATABASE gestion_universitaire_jpa CHARACTER SET utf8mb4;
USE gestion_universitaire_jpa;

CREATE TABLE departement (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100)
);

CREATE TABLE etudiant (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100),
    prenom VARCHAR(100),
    age INT,
    email VARCHAR(150),
    departement_id BIGINT NOT NULL,
    FOREIGN KEY (departement_id) REFERENCES departement(id)
);

CREATE TABLE cours (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titre VARCHAR(100),
    coefficient INT
);

CREATE TABLE carte_etudiant (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(50) UNIQUE,
    date_expiration DATE,
    etudiant_id BIGINT NOT NULL UNIQUE,
    FOREIGN KEY (etudiant_id) REFERENCES etudiant(id)
);

CREATE TABLE etudiant_cours (
    etudiant_id BIGINT,
    cours_id BIGINT,
    PRIMARY KEY (etudiant_id, cours_id),
    FOREIGN KEY (etudiant_id) REFERENCES etudiant(id),
    FOREIGN KEY (cours_id) REFERENCES cours(id)
);
