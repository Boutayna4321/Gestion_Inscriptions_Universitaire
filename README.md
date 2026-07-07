# Gestion des Inscriptions Universitaires

Application desktop Java Swing pour la gestion des inscriptions universitaires, développée avec une architecture MVC et une base de données MySQL.

## Table des matières

- [Fonctionnalités](#fonctionnalités)
- [Technologies](#technologies)
- [Prérequis](#prérequis)
- [Installation](#installation)
- [Configuration](#configuration)
- [Lancement](#lancement)
- [Structure du projet](#structure-du-projet)
- [Docker](#docker)
- [Documentation](#documentation)

## Fonctionnalités

### Gestion des étudiants
- Ajout, modification, suppression d'étudiants
- Recherche multicritères (nom, prénom, CNE, email, filière, niveau)
- Validation des données (unicité CNE/email, format email)
- Affichage des statistiques par filière et niveau
- Gestion des niveaux d'étude et filières

### Gestion des enseignants
- Ajout, modification, suppression d'enseignants
- Recherche par ID, email ou terme
- Filtrage par département
- Validation de l'email avec regex
- Gestion des statuts (permanent, vacataire, invité)

### Gestion des cours
- Création, modification, suppression de cours
- Attribution des enseignants responsables
- Gestion des crédits, capacités, semestres
- Recherche par titre, code, enseignant, semestre
- Calcul du taux de remplissage
- Validation du code cours (format alphanumérique)

### Gestion des inscriptions
- Inscription des étudiants aux cours
- Validation et annulation d'inscriptions
- Gestion des statuts (en attente, validée, rejetée, annulée, liste d'attente)
- Vérification de la capacité maximale
- Historique des inscriptions par étudiant/cours
- Filtrage par statut

### Gestion des utilisateurs et authentification
- Authentification par username/password
- Rôles : Administrateur, Étudiant, Secrétaire, Enseignant
- Hachage sécurisé des mots de passe (BCrypt)
- Gestion des sessions utilisateur
- Changement de mot de passe avec validation
- Activation/désactivation des comptes

## Technologies

- **Langage** : Java 21
- **Interface** : Java Swing
- **Base de données** : MySQL 8.0
- **Driver JDBC** : MySQL Connector/J
- **Architecture** : MVC (Modèle-Vue-Contrôleur)
- **Modules** : Java Platform Module System (JPMS)
- **Containerisation** : Docker & Docker Compose

## Prérequis

- Java 21 JDK
- MySQL 8.0
- Maven ou Gradle (optionnel, compilation manuelle possible)
- Docker et Docker Compose (optionnel)

## Installation

### 1. Cloner le projet

```bash
git clone https://github.com/username/Gestion_Inscriptions_Universitaire.git
cd Gestion_Inscriptions_Universitaire
```

### 2. Configuration de la base de données

Créer la base de données MySQL :

```sql
CREATE DATABASE gestion_inscriptions_universite CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. Configuration de la connexion

Modifier les paramètres de connexion dans `src/util/DatabaseConnection.java` :

```java
private static final String URL = "jdbc:mysql://localhost:3306/gestion_inscriptions_universite";
private static final String USER = "root";
private static final String PASSWORD = "votre_mot_de_passe";
```

Ou utiliser les variables d'environnement :
```bash
export DB_URL="jdbc:mysql://localhost:3306/gestion_inscriptions_universite"
export DB_USER="root"
export DB_PASSWORD="votre_mot_de_passe"
```

### 4. Compilation

```bash
javac --module-source-path src -d out $(find src -name "*.java")
```

### 5. Lancement

```bash
java --module-path out -m Gestion_Inscriptions_Universite/main.main
```

## Lancement avec Docker

```bash
docker-compose up --build
```

L'application sera accessible via l'interface graphique. La base de données MySQL est automatiquement créée et configurée.

## Structure du projet

```
Gestion_Inscriptions_Universitaire/
├── src/
│   ├── main/
│   │   └── main.java                 # Point d'entrée de l'application
│   ├── controller/                   # Couche contrôleur (logique métier)
│   │   ├── EtudiantController.java
│   │   ├── EnseignantController.java
│   │   ├── CoursController.java
│   │   ├── InscriptionController.java
│   │   └── UtilisateurController.java
│   ├── model/                        # Couche modèle (entités)
│   │   ├── Etudiant.java
│   │   ├── Enseignant.java
│   │   ├── Cours.java
│   │   ├── Inscription.java
│   │   ├── Utilisateur.java
│   │   ├── Departement.java
│   │   ├── Filiere.java
│   │   └── NiveauEtude.java
│   ├── view/                         # Couche vue (interfaces Swing)
│   ├── dao/                          # Couche d'accès aux données
│   ├── util/                         # Classes utilitaires
│   │   ├── DatabaseConnection.java
│   │   ├── PasswordUtil.java
│   │   └── ValidationUtil.java
│   └── module-info.java              # Configuration du module Java
├── Dockerfile
├── docker-compose.yml
├── .dockerignore
└── README.md
```

## Architecture

Le projet suit le pattern **MVC (Modèle-Vue-Contrôleur)** :

- **Modèle** : Classes entités (`Etudiant`, `Enseignant`, `Cours`, `Inscription`, `Utilisateur`) avec leurs relations et méthodes utilitaires
- **Vue** : Interfaces graphiques Swing (à compléter dans `view/`)
- **Contrôleur** : Logique métier, validation des données, coordination entrevue et modèle
- **DAO** : Accès aux données, requêtes SQL, mapping objet-relationnel

## Docker

Le projet inclut une configuration Docker complète :

- **Dockerfile** : Image eclipse-temurin:21-jdk avec Xvfb pour le support GUI
- **docker-compose.yml** : Orchestration MySQL + application
- **Variables d'environnement** : Configuration flexible de la connexion base de données

## Documentation

Pour plus de détails sur l'architecture et le développement, consultez le dossier [`docs/`](docs/) :

- [Architecture du projet](docs/architecture.md)
- [Guide de développement](docs/development.md)
- [Base de données](docs/database.md)
- [Sécurité](docs/security.md)

## Auteur

Projet développé dans le cadre de la gestion des inscriptions universitaires.
