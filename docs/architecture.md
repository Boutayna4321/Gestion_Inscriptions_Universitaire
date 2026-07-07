# Architecture du Projet

## Vue d'ensemble

Ce projet suit l'architecture **MVC (Modèle-Vue-Contrôleur)** avec une couche supplémentaire DAO pour l'accès aux données. Cette architecture permet une séparation claire des responsabilités et facilite la maintenance et l'évolution du code.

## Structure des couches

```
┌─────────────────────────────────────────────────────────────┐
│                        Vue (Swing)                          │
│  Interfaces graphiques, formulaires, tableaux               │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                   Contrôleur (Controller)                    │
│  Logique métier, validation, coordination                    │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                    Modèle (Model)                            │
│  Entités métier, relations, enums, méthodes utilitaires      │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                       DAO                                     │
│  Accès aux données, requêtes SQL, mapping                    │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                    Base de données (MySQL)                   │
└─────────────────────────────────────────────────────────────┘
```

## Couche Modèle (Model)

La couche modèle contient les entités métier du système. Chaque classe modèle représente une table de la base de données.

### Entités principales

#### Etudiant
Représente un étudiant inscrit dans l'université.

**Attributs clés :**
- `id` : Identifiant unique
- `nom`, `prenom` : Nom et prénom
- `cne` : Code National de l'Étudiant (unique)
- `email` : Adresse email (unique)
- `telephone` : Numéro de téléphone
- `dateNaissance` : Date de naissance
- `lieuNaissance` : Lieu de naissance
- `idNiveauEtude` : Référence vers le niveau d'étude
- `idFiliere` : Référence vers la filière
- `anneeEntree` : Année d'entrée à l'université
- `creditsAcquis` : Nombre de crédits acquis
- `moyenneGenerale` : Moyenne générale (BigDecimal)
- `actif` : Statut actif/inactif

**Relations :**
- `NiveauEtude` : Niveau d'étude de l'étudiant
- `Filiere` : Filière de l'étudiant

**Méthodes utilitaires :**
- `getAge()` : Calcule l'âge à partir de la date de naissance
- `getNomComplet()` : Retourne le nom complet (prénom + nom)
- `aAgeMinimum()` : Vérifie si l'étudiant a au moins 18 ans
- `peutAccederAuNiveau(NiveauEtude)` : Vérifie les prérequis de niveau

#### Enseignant
Représente un enseignant de l'université.

**Attributs clés :**
- `id` : Identifiant unique
- `nom`, `prenom` : Nom et prénom
- `email` : Adresse email (unique)
- `telephone` : Numéro de téléphone
- `idDepartement` : Référence vers le département
- `statut` : Statut (PERMANENT, VACATAIRE, INVITE)
- `maxHeuresSemestre` : Nombre maximum d'heures par semestre
- `actif` : Statut actif/inactif

**Relations :**
- `Departement` : Département d'affectation

**Méthodes utilitaires :**
- `getNomComplet()` : Retourne le nom complet
- `peutPrendreHeuresSupplementaires(int, int)` : Vérifie la disponibilité horaire

#### Cours
Représente un cours dispensé dans l'université.

**Attributs clés :**
- `id` : Identifiant unique
- `code` : Code unique du cours (ex: INFO101)
- `titre` : Intitulé du cours
- `description` : Description détaillée
- `idEnseignantResponsable` : Enseignant responsable
- `credits` : Nombre de crédits ECTS
- `heuresCours`, `heuresTd`, `heuresTp` : Répartition horaire
- `capaciteMaximale` : Nombre maximum d'étudiants
- `coefficient` : Coefficient dans le calcul des moyennes
- `typeCours` : OBLIGATOIRE, OPTIONNEL, LIBRE
- `modeEvaluation` : CONTROLE_CONTINU, EXAMEN_FINAL, MIXTE
- `jourSemaine` : Jour de la semaine
- `heureDebut`, `heureFin` : Horaires du cours
- `dateOuvertureInscriptions`, `dateFermetureInscriptions` : Période d'inscription
- `actif` : Statut actif/inactif

**Relations :**
- `Enseignant` : Enseignant responsable
- `NiveauEtude` : Niveau requis pour s'inscrire

**Méthodes utilitaires :**
- `getTotalHeures()` : Calcule le nombre total d'heures
- `inscriptionsOuvertes()` : Vérifie si les inscriptions sont ouvertes
- `conflitHoraire(Cours)` : Détecte les conflits d'emploi du temps

#### Inscription
Représente l'inscription d'un étudiant à un cours.

**Attributs clés :**
- `id` : Identifiant unique
- `idEtudiant` : Référence vers l'étudiant
- `idCours` : Référence vers le cours
- `statut` : EN_ATTENTE, VALIDEE, REJETEE, ANNULEE, LISTE_ATTENTE
- `dateInscription` : Date de l'inscription
- `dateValidation` : Date de validation
- `idValidateur` : Utilisateur ayant validé
- `motifRejet` : Motif du rejet le cas échéant
- `priorite` : Priorité d'inscription
- `noteCc`, `noteExamen`, `noteFinale` : Notes
- `statutAcademique` : INSCRIT, PRESENT, ABSENT, DEFAILLANT

**Relations :**
- `Etudiant` : Étudiant inscrit
- `Cours` : Cours concerné

**Méthodes utilitaires :**
- `estValidee()` : Vérifie si l'inscription est validée
- `aReussi()` : Vérifie si l'étudiant a réussi (note >= 10)
- `calculerNoteFinale()` : Calcule la note finale selon le mode d'évaluation
- `valider(Integer)` : Valide l'inscription
- `rejeter(Integer, String)` : Rejette l'inscription avec motif

#### Utilisateur
Représente un utilisateur du système (authentification et autorisation).

**Attributs clés :**
- `id` : Identifiant unique
- `username` : Nom d'utilisateur (unique)
- `password` : Mot de passe hashé
- `email` : Adresse email (unique)
- `role` : ADMIN, ETUDIANT, SECRETAIRE, ENSEIGNANT
- `actif` : Compte actif/inactif
- `dateCreation` : Date de création du compte
- `dernierConnexion` : Dernière connexion
- `etudiantId` : Référence vers l'étudiant si applicable

**Rôles disponibles :**
- `ADMIN` : Administrateur (accès complet)
- `ETUDIANT` : Étudiant (accès limité)
- `SECRETAIRE` : Secrétaire (gestion administrative)
- `ENSEIGNANT` : Enseignant (gestion des cours)

**Méthodes utilitaires :**
- `isAdmin()`, `isEtudiant()`, `isSecretaire()`, `isEnseignant()`
- `aPrivilegesAdmin()` : Vérifie les privilèges administratifs
- `peutSeConnecter()` : Vérifie si le compte est actif

### Autres entités

#### Departement
Représente un département universitaire.

#### Filiere
Représente une filière d'étude (ex: Informatique, Mathématiques).

#### NiveauEtude
Représente un niveau d'étude (ex: Licence, Master, Doctorat).

## Couche Contrôleur (Controller)

Les contrôleurs contiennent la logique métier et font le lien entre la vue et le modèle.

### Responsabilités des contrôleurs

1. **Validation des données** : Vérification de l'intégrité et de la cohérence des données
2. **Logique métier** : Règles métier spécifiques à chaque entité
3. **Coordination** : Appel aux DAO pour les opérations CRUD
4. **Gestion des erreurs** : Capture et traitement des exceptions
5. **Retour utilisateur** : Messages de succès/erreur via JOptionPane

### Contrôleurs existants

#### EtudiantController
- Ajout, modification, suppression d'étudiants
- Recherche multicritères
- Validation CNE/email unique
- Statistiques par filière et niveau
- Validation du format de date

#### EnseignantController
- Ajout, modification, suppression d'enseignants
- Recherche par ID, email, département
- Validation de l'email avec regex
- Gestion des statuts (permanent, vacataire, invité)

#### CoursController
- Création, modification, suppression de cours
- Validation du code cours (format alphanumérique)
- Vérification de la disponibilité
- Calcul du taux de remplissage
- Recherche par titre, code, enseignant, semestre
- Gestion des crédits et capacités

#### InscriptionController
- Inscription aux cours
- Validation et annulation
- Gestion des statuts
- Historique par étudiant/cours
- Filtrage par statut
- Vérification des capacités

#### UtilisateurController
- Authentification
- Gestion des rôles et permissions
- Changement de mot de passe
- Activation/désactivation des comptes
- Statistiques utilisateurs

## Couche DAO (Data Access Object)

La couche DAO est responsable de l'accès aux données et des opérations CRUD sur la base de données.

### Pattern DAO

Chaque entité possède son propre DAO qui encapsule :
- Les connexions à la base de données
- Les requêtes SQL
- Le mapping entre objets Java et enregistrements SQL

### Opérations standard

- **Create** : Insertion d'un nouvel enregistrement
- **Read** : Récupération par ID, par critère, ou tous les enregistrements
- **Update** : Modification d'un enregistrement existant
- **Delete** : Suppression d'un enregistrement

## Couche Vue (View)

La couche vue contient les interfaces graphiques Swing.

### Types d'interfaces

- **Fenêtres principales** : Navigation entre les modules
- **Formulaires** : Saisie des données (étudiants, enseignants, cours)
- **Tableaux** : Affichage des listes avec JTable
- **Dialogs** : Confirmations, messages d'erreur

## Sécurité

### Authentification
- Mots de passe hashés avec BCrypt (PasswordUtil)
- Validation des identifiants via UtilisateurDAO

### Autorisation
- Vérification des rôles avant chaque action sensible
- Les admins peuvent modifier/supprimer n'importe quel utilisateur
- Les utilisateurs ne peuvent modifier que leurs propres données

### Validation
- Validation systématique des entrées utilisateur
- Protection contre les injections SQL (requêtes préparées)
- Vérification de l'unicité des champs (CNE, email, username)

## Gestion des erreurs

### Stratégie
- Capture des exceptions au niveau des contrôleurs
- Affichage de messages utilisateur via JOptionPane
- Logging des erreurs pour le débogage
- Retour de résultats structurés (ResultatOperation)

### Types d'erreurs gérées
- Erreurs de validation (champs obligatoires, formats)
- Erreurs de base de données (connexion, contraintes)
- Erreurs métier (doublons, capacités atteintes)
