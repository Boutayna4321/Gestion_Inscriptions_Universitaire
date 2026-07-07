# Guide de Développement

## Philosophie du projet

Ce projet a été développé en suivant les principes suivants :

1. **Séparation des responsabilités** : Chaque couche a un rôle bien défini
2. **Validation préventive** : Les données sont validées avant toute opération
3. **Expérience utilisateur** : Feedback immédiat via des messages clairs
4. **Maintenabilité** : Code modulaire et documenté
5. **Sécurité** : Authentification, autorisation, validation des entrées

## Choix technologiques

### Java Swing
- **Pourquoi** : Simple, natif, pas de dépendances externes
- **Alternatives considérées** : JavaFX (plus moderne mais plus complexe), Electron (trop lourd)
- **Avantages** : Léger, fonctionne sur tous les OS, supporté depuis longtemps

### MySQL
- **Pourquoi** : Robuste, gratuit, largement utilisé, bon support JDBC
- **Alternatives considérées** : PostgreSQL, SQLite
- **Avantages** : Performance, fiabilité, outils d'administration matures

### Architecture MVC
- **Pourquoi** : Séparation claire, testabilité, maintenance facile
- **Couche DAO ajoutée** : Encapsule l'accès aux données, facilite les changements de SGBD

### JPMS (Java Platform Module System)
- **Pourquoi** : encapsulation forte, résolution des dépendances, sécurité
- **Avantages** : Meilleure organisation du code, pas de classpath chaotique

## Patterns utilisés

### MVC (Modèle-Vue-Contrôleur)
```
Vue → Contrôleur → Modèle → DAO → Base de données
```

### DAO (Data Access Object)
Chaque entité a son DAO qui gère :
- La connexion à la base de données
- Les requêtes SQL
- Le mapping objet-SQL

### Singleton (DatabaseConnection)
La connexion à la base de données utilise un pattern Singleton pour éviter les connexions multiples.

### Validation
- Validation dans les contrôleurs avant traitement
- Validation dans les DAO pour les contraintes d'unicité
- Messages d'erreur spécifiques et actionnables

## Conventions de code

### Nommage
- **Classes** : PascalCase (ex: `EtudiantController`)
- **Méthodes** : camelCase (ex: `ajouterEtudiant`)
- **Constantes** : UPPER_SNAKE_CASE (ex: `EMAIL_PATTERN`)
- **Packages** : minuscules (ex: `controller`, `model`, `dao`)

### Organisation
- Un contrôleur par entité métier
- Un DAO par entité métier
- Un modèle par entité métier
- Classes utilitaires dans le package `util`

### Gestion des erreurs
- Retour de messages descriptifs (pas d'exceptions silencieuses)
- Utilisation de `JOptionPane` pour le feedback utilisateur
- Logging des exceptions avec `e.printStackTrace()`

## Workflow de développement

### Ajout d'une nouvelle entité

1. **Créer le modèle** (`model/NouvelleEntite.java`)
   - Attributs avec getters/setters
   - Constructeurs
   - Méthodes utilitaires
   - Enums si nécessaire

2. **Créer le DAO** (`dao/NouvelleEntiteDAO.java`)
   - Connexion à la base de données
   - Méthodes CRUD
   - Requêtes SQL préparées

3. **Créer le contrôleur** (`controller/NouvelleEntiteController.java`)
   - Logique métier
   - Validation des données
   - Appels au DAO
   - Messages utilisateur

4. **Créer la vue** (`view/NouvelleEntiteView.java`)
   - Interface Swing
   - Formulaires de saisie
   - Tableaux d'affichage
   - Boutons d'action

5. **Tester** :
   - Validation des données
   - Opérations CRUD
   - Cas d'erreur

### Ajout d'une nouvelle fonctionnalité

1. **Analyser** : Quel contrôleur est concerné ?
2. **Modifier** : Ajouter la logique dans le contrôleur
3. **Tester** : Vérifier le bon fonctionnement
4. **Documenter** : Mettre à jour le README si nécessaire

## Bonnes pratiques appliquées

### Validation
- ✅ Validation systématique des entrées
- ✅ Messages d'erreur clairs et spécifiques
- ✅ Vérification de l'unicité avant insertion
- ✅ Patterns regex pour les formats (email, dates, codes)

### Sécurité
- ✅ Mots de passe hashés (BCrypt)
- ✅ Vérification des rôles et permissions
- ✅ Requêtes SQL préparées (pas d'injection)
- ✅ Validation des sessions utilisateur

### Maintenabilité
- ✅ Code modulaire et réutilisable
- ✅ Méthodes courtes et focalisées
- ✅ Noms explicites
- ✅ Documentation en français

### UX (Expérience utilisateur)
- ✅ Messages de confirmation
- ✅ Dialogues de confirmation pour actions destructives
- ✅ Feedback immédiat après chaque action
- ✅ Recherche multicritères

## Défis rencontrés et solutions

### Défi 1 : Gestion des relations entre entités
**Problème** : Comment charger les relations (ex: enseignant d'un cours) sans requêtes multiples ?

**Solution** : Chargement paresseux (lazy loading) dans les contrôleurs avec méthodes dédiées.

### Défi 2 : Validation des données
**Problème** : Où placer la validation ? Dans le modèle, le contrôleur ou la vue ?

**Solution** : Validation dans le contrôleur (logique métier) + validation DAO (contraintes BDD).

### Défi 3 : Affichage des erreurs
**Problème** : Comment afficher les erreurs sans bloquer l'interface ?

**Solution** : Utilisation de `JOptionPane` pour les messages synchrones, logging pour le débogage.

### Défi 4 : Authentification
**Problème** : Comment gérer les sessions et les rôles ?

**Solution** : Pattern singleton pour l'utilisateur connecté, enum pour les rôles, vérifications dans chaque contrôleur.

## Tests

### Tests manuels
- Création/modification/suppression de chaque entité
- Vérification des validations
- Test des cas d'erreur
- Vérification des contraintes d'unicité

### Tests à implémenter
- Tests unitaires des contrôleurs
- Tests d'intégration DAO
- Tests de validation
- Tests d'authentification

## Évolutions prévues

### Court terme
- [ ] Compléter les vues Swing
- [ ] Ajouter des rapports et statistiques
- [ ] Implémenter l'export PDF/Excel

### Moyen terme
- [ ] Ajouter un système de notifications
- [ ] Implémenter un moteur de recherche avancé
- [ ] Ajouter la gestion des notes et des absences

### Long terme
- [ ] Migration vers une architecture web (Spring Boot)
- [ ] API REST pour intégration mobile
- [ ] Système de paiement en ligne

## Contribution

1. Fork le projet
2. Créer une branche (`git checkout -b feature/nouvelle-fonctionnalite`)
3. Commit les modifications (`git commit -am 'Ajout de X'`)
4. Push vers la branche (`git push origin feature/nouvelle-fonctionnalite`)
5. Créer une Pull Request
