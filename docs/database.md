# Base de Données

## Vue d'ensemble

La base de données MySQL stocke toutes les données du système de gestion des inscriptions universitaires. Elle est conçue pour être relationnelle, normalisée et performante.

## Schéma relationnel

```
┌──────────────┐       ┌──────────────┐       ┌──────────────┐
│  Utilisateur │       │   Etudiant   │       │  Enseignant  │
├──────────────┤       ├──────────────┤       ├──────────────┤
│ id           │       │ id           │       │ id           │
│ username     │       │ nom          │       │ nom          │
│ password     │       │ prenom       │       │ prenom       │
│ email        │       │ cne          │       │ email        │
│ role         │       │ email        │       │ telephone    │
│ actif        │       │ telephone    │       │ id_departement│
│ etudiant_id  │───────│ id_niveau    │       │ statut       │
└──────────────┘       │ id_filiere   │       │ max_heures   │
                       │ date_naissance│      │ actif        │
                       │ annee_entree  │       └──────────────┘
                       │ credits_acquis│
                       │ moyenne_gen   │
                       │ actif         │
                       └──────────────┘
                              │
              ┌───────────────┼───────────────┐
              │               │               │
       ┌──────┴──────┐ ┌──────┴──────┐ ┌──────┴──────┐
       │  NiveauEtude │ │   Filiere   │ │ Departement │
       ├──────────────┤ ├──────────────┤ ├──────────────┤
       │ id           │ │ id           │ │ id           │
       │ code         │ │ code         │ │ code         │
       │ libelle      │ │ libelle      │ │ nom          │
       │ description  │ │ description  │ └──────────────┘
       └──────────────┘ └──────────────┘

┌──────────────┐       ┌──────────────┐
│    Cours     │       │ Inscription  │
├──────────────┤       ├──────────────┤
│ id           │       │ id           │
│ code         │       │ id_etudiant  │
│ titre        │       │ id_cours     │
│ description  │       │ date_inscr   │
│ id_enseignant │◄──────│ statut       │
│ credits      │       │ date_valid   │
│ heures_cours │       │ id_validateur│
│ heures_td    │       │ motif_rejet  │
│ heures_tp    │       │ priorite     │
│ capacite_max │       │ note_cc      │
│ coefficient  │       │ note_examen  │
│ type_cours   │       │ note_finale  │
│ mode_eval    │       │ statut_acad  │
│ jour         │       └──────────────┘
│ heure_debut  │
│ heure_fin    │
│ date_ouv_ins │
│ date_fer_ins │
│ actif        │
└──────────────┘
```

## Tables principales

### utilisateurs
Stocke les comptes utilisateurs pour l'authentification et l'autorisation.

```sql
CREATE TABLE utilisateurs (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    role ENUM('admin', 'etudiant', 'secretaire', 'enseignant') NOT NULL,
    actif BOOLEAN DEFAULT TRUE,
    date_creation DATETIME DEFAULT CURRENT_TIMESTAMP,
    dernier_connexion DATETIME,
    etudiant_id INT NULL,
    FOREIGN KEY (etudiant_id) REFERENCES etudiants(id) ON DELETE SET NULL
);
```

### etudiants
Stocke les informations des étudiants.

```sql
CREATE TABLE etudiants (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    cne VARCHAR(20) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    telephone VARCHAR(20),
    date_naissance DATE,
    lieu_naissance VARCHAR(100),
    id_niveau INT,
    id_filiere INT,
    annee_entree INT,
    credits_acquis INT DEFAULT 0,
    moyenne_generale DECIMAL(4,2),
    actif BOOLEAN DEFAULT TRUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (id_niveau) REFERENCES niveaux_etude(id),
    FOREIGN KEY (id_filiere) REFERENCES filieres(id)
);
```

### enseignants
Stocke les informations des enseignants.

```sql
CREATE TABLE enseignants (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    telephone VARCHAR(20),
    id_departement INT,
    statut ENUM('permanent', 'vacataire', 'invite') DEFAULT 'permanent',
    max_heures_semestre INT DEFAULT 200,
    actif BOOLEAN DEFAULT TRUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (id_departement) REFERENCES departements(id)
);
```

### cours
Stocke les informations des cours.

```sql
CREATE TABLE cours (
    id INT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(20) UNIQUE NOT NULL,
    titre VARCHAR(100) NOT NULL,
    description TEXT,
    id_enseignant_responsable INT,
    credits INT NOT NULL,
    heures_cours INT DEFAULT 0,
    heures_td INT DEFAULT 0,
    heures_tp INT DEFAULT 0,
    capacite_maximale INT NOT NULL,
    coefficient DECIMAL(3,2) DEFAULT 1.00,
    type_cours ENUM('obligatoire', 'optionnel', 'libre') DEFAULT 'obligatoire',
    mode_evaluation ENUM('controle_continu', 'examen_final', 'mixte') DEFAULT 'mixte',
    lieu VARCHAR(100),
    jour_semaine VARCHAR(20),
    heure_debut TIME,
    heure_fin TIME,
    date_ouverture_inscriptions DATETIME,
    date_fermeture_inscriptions DATETIME,
    actif BOOLEAN DEFAULT TRUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (id_enseignant_responsable) REFERENCES enseignants(id)
);
```

### inscriptions
Stocke les inscriptions des étudiants aux cours.

```sql
CREATE TABLE inscriptions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_etudiant INT NOT NULL,
    id_cours INT NOT NULL,
    date_inscription DATETIME DEFAULT CURRENT_TIMESTAMP,
    statut ENUM('en_attente', 'validee', 'rejetee', 'annulee', 'liste_attente') DEFAULT 'en_attente',
    date_validation DATETIME,
    id_validateur INT,
    motif_rejet TEXT,
    priorite INT DEFAULT 0,
    note_cc DECIMAL(4,2),
    note_examen DECIMAL(4,2),
    note_finale DECIMAL(4,2),
    statut_academique ENUM('inscrit', 'present', 'absent', 'defaillant') DEFAULT 'inscrit',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_etudiant) REFERENCES etudiants(id) ON DELETE CASCADE,
    FOREIGN KEY (id_cours) REFERENCES cours(id) ON DELETE CASCADE,
    FOREIGN KEY (id_validateur) REFERENCES utilisateurs(id),
    UNIQUE KEY unique_inscription (id_etudiant, id_cours)
);
```

### Tables de référence

#### departements
```sql
CREATE TABLE departements (
    id INT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(10) UNIQUE NOT NULL,
    nom VARCHAR(100) NOT NULL,
    description TEXT
);
```

#### filieres
```sql
CREATE TABLE filieres (
    id INT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(10) UNIQUE NOT NULL,
    libelle VARCHAR(100) NOT NULL,
    description TEXT
);
```

#### niveaux_etude
```sql
CREATE TABLE niveaux_etude (
    id INT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(10) UNIQUE NOT NULL,
    libelle VARCHAR(50) NOT NULL,
    description TEXT,
    ordre INT
);
```

## Index et performances

### Index créés pour optimiser les requêtes

```sql
-- Recherche d'étudiants par CNE
CREATE INDEX idx_etudiants_cne ON etudiants(cne);

-- Recherche d'étudiants par email
CREATE INDEX idx_etudiants_email ON etudiants(email);

-- Recherche d'enseignants par email
CREATE INDEX idx_enseignants_email ON enseignants(email);

-- Recherche de cours par code
CREATE INDEX idx_cours_code ON cours(code);

-- Recherche d'inscriptions par étudiant
CREATE INDEX idx_inscriptions_etudiant ON inscriptions(id_etudiant);

-- Recherche d'inscriptions par cours
CREATE INDEX idx_inscriptions_cours ON inscriptions(id_cours);

-- Filtrage des inscriptions par statut
CREATE INDEX idx_inscriptions_statut ON inscriptions(statut);
```

## Contraintes d'intégrité

### Clés étrangères
- Toutes les relations sont définies avec des clés étrangères
- Suppression en cascade pour les inscriptions (si un étudiant ou un cours est supprimé)

### Contraintes d'unicité
- `cne` unique pour les étudiants
- `email` unique pour les étudiants et enseignants
- `code` unique pour les cours
- `username` unique pour les utilisateurs
- `(id_etudiant, id_cours)` unique pour les inscriptions

### Validation au niveau base de données
- `CHECK` constraints pour les notes (0-20)
- `NOT NULL` sur les champs obligatoires
- `DEFAULT` values pour les champs optionnels

## Sécurité

### Authentification
- Mots de passe hashés avec BCrypt (jamais stockés en clair)
- Vérification des identifiants via requêtes préparées

### Autorisation
- Rôles définis dans la table `utilisateurs`
- Vérification des permissions dans les contrôleurs

### Protection
- Requêtes SQL préparées (pas d'injection SQL)
- Validation des entrées avant insertion
- Gestion des erreurs sans fuite d'informations sensibles

## Sauvegarde et maintenance

### Sauvegarde
```bash
# Export de la base de données
mysqldump -u root -p gestion_inscriptions_universite > backup.sql

# Import de la base de données
mysql -u root -p gestion_inscriptions_universite < backup.sql
```

### Maintenance
- VACUUM régulier pour optimiser les tables
- Analyse des requêtes lentes
- Archivage des anciennes inscriptions
