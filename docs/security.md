# Sécurité

## Authentification

### Hachage des mots de passe

Les mots de passe ne sont jamais stockés en clair dans la base de données. Nous utilisons **BCrypt** pour le hachage.

```java
// Hashage d'un mot de passe
String hash = PasswordUtil.hashPassword("monMotDePasse");

// Vérification d'un mot de passe
boolean ok = PasswordUtil.verifyPassword("monMotDePasse", hash);
```

**Avantages de BCrypt :**
- Algorithme adaptatif (peut être augmenté avec le temps)
- Salage automatique
- Résistant aux attaques par force brute
- Standard de l'industrie

### Processus d'authentification

1. L'utilisateur saisit son username et password
2. Le contrôleur appelle `utilisateurDAO.authentifier(username, password)`
3. Le DAO récupère l'utilisateur par username
4. Le mot de passe est vérifié avec BCrypt
5. Si valide, l'utilisateur est connecté et stocké dans la session

```java
public ResultatOperation<Utilisateur> authentifier(String username, String password) {
    Optional<Utilisateur> utilisateurOpt = utilisateurDAO.authentifier(username, password);
    if (utilisateurOpt.isPresent()) {
        this.utilisateurConnecte = utilisateurOpt.get();
        return ResultatOperation.succes(this.utilisateurConnecte);
    }
    return ResultatOperation.echec("Identifiants incorrects");
}
```

## Autorisation

### Rôles et permissions

Le système définit 4 rôles avec des niveaux d'accès différents :

| Rôle | Description | Permissions |
|------|-------------|-------------|
| ADMIN | Administrateur | Accès complet à toutes les fonctionnalités |
| SECRETAIRE | Secrétaire | Gestion des étudiants, enseignants, cours, inscriptions |
| ENSEIGNANT | Enseignant | Consultation et gestion de ses cours |
| ETUDIANT | Étudiant | Consultation de ses inscriptions et notes |

### Vérification des permissions

Chaque action sensible vérifie les permissions :

```java
// Exemple : suppression d'utilisateur
public ResultatOperation<Boolean> supprimerUtilisateur(int id) {
    if (!estAdmin()) {
        return ResultatOperation.echec("Seuls les administrateurs peuvent supprimer");
    }
    
    if (utilisateurConnecte.getId() == id) {
        return ResultatOperation.echec("Vous ne pouvez pas supprimer votre propre compte");
    }
    
    // ... suppression
}
```

### Méthodes de vérification

- `estAdmin()` : Vérifie si l'utilisateur est admin
- `peutModifierUtilisateur(int id)` : Vérifie si l'utilisateur peut modifier un autre utilisateur
- `peutModifierMotDePasse(int id)` : Vérifie si l'utilisateur peut changer un mot de passe
- `aPrivilegesAdmin()` : Vérifie les privilèges administratifs

## Validation des entrées

### Validation côté contrôleur

Toutes les entrées utilisateur sont validées avant traitement :

```java
// Validation de l'email
if (!email.contains("@") || !email.contains(".")) {
    return ResultatOperation.echec("Format d'email invalide");
}

// Validation du CNE
if (etudiantDAO.existeCNE(cne)) {
    return ResultatOperation.echec("Ce CNE existe déjà");
}
```

### Validation côté DAO

Les DAO utilisent des requêtes préparées pour éviter les injections SQL :

```java
public Etudiant getEtudiantById(int id) {
    String sql = "SELECT * FROM etudiants WHERE id = ?";
    PreparedStatement stmt = connection.prepareStatement(sql);
    stmt.setInt(1, id);
    ResultSet rs = stmt.executeQuery();
    // ...
}
```

### Patterns de validation

- **Email** : `^[A-Za-z0-9+_.-]+@(.+)$`
- **Username** : `^[a-zA-Z0-9_]{3,20}$`
- **Code cours** : `^[A-Z0-9]{3,10}$`
- **Année académique** : `^\d{4}-\d{4}$`
- **Semestre** : S1, S2, S3, S4, S5, S6
