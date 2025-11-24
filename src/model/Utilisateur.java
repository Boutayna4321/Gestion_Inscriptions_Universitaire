package model;

import java.time.LocalDateTime;

/**
 * Classe modèle représentant un utilisateur du système
 * Gère l'authentification et l'autorisation (admin/étudiant/secrétaire/enseignant)
 */
public class Utilisateur {
    private int id;
    private String username;
    private String password; // Sera hashé
    private String email;
    private Role role;
    private boolean actif;
    private LocalDateTime dateCreation;
    private LocalDateTime dernierConnexion;
    
    // Référence vers l'étudiant si l'utilisateur est un étudiant
    private Integer etudiantId;
    
    /**
     * Énumération des rôles disponibles
     */
    public enum Role {
        ADMIN("admin", "Administrateur"),
        ETUDIANT("etudiant", "Étudiant"),
        SECRETAIRE("secretaire", "Secrétaire"),
        ENSEIGNANT("enseignant", "Enseignant");
        
        private String value;
        private String description;
        
        Role(String value, String description) {
            this.value = value;
            this.description = description;
        }
        
        public String getValue() {
            return value;
        }
        
        public String getDescription() {
            return description;
        }
        
        /**
         * Trouve un rôle par sa valeur string
         */
        public static Role fromValue(String value) {
            if (value == null) return null;
            
            for (Role role : Role.values()) {
                if (role.value.equalsIgnoreCase(value)) {
                    return role;
                }
            }
            throw new IllegalArgumentException("Rôle inconnu: " + value);
        }
        
        @Override
        public String toString() {
            return description;
        }
    }
    
    // Constructeurs
    public Utilisateur() {
        this.dateCreation = LocalDateTime.now();
        this.actif = true;
    }
    
    public Utilisateur(String username, String password, String email, Role role) {
        this();
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
    }
    
    public Utilisateur(int id, String username, String password, String email, 
                      Role role, boolean actif, LocalDateTime dateCreation, 
                      LocalDateTime dernierConnexion, Integer etudiantId) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
        this.actif = actif;
        this.dateCreation = dateCreation;
        this.dernierConnexion = dernierConnexion;
        this.etudiantId = etudiantId;
    }
    
    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public Role getRole() {
        return role;
    }
    
    public void setRole(Role role) {
        this.role = role;
    }
    
    public boolean isActif() {
        return actif;
    }
    
    public void setActif(boolean actif) {
        this.actif = actif;
    }
    
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    public LocalDateTime getDernierConnexion() {
        return dernierConnexion;
    }
    
    public void setDernierConnexion(LocalDateTime dernierConnexion) {
        this.dernierConnexion = dernierConnexion;
    }
    
    public Integer getEtudiantId() {
        return etudiantId;
    }
    
    public void setEtudiantId(Integer etudiantId) {
        this.etudiantId = etudiantId;
    }
    
    // Méthodes utilitaires
    public boolean isAdmin() {
        return Role.ADMIN.equals(this.role);
    }
    
    public boolean isEtudiant() {
        return Role.ETUDIANT.equals(this.role);
    }
    
    public boolean isSecretaire() {
        return Role.SECRETAIRE.equals(this.role);
    }
    
    public boolean isEnseignant() {
        return Role.ENSEIGNANT.equals(this.role);
    }
    
    /**
     * Vérifie si l'utilisateur a des privilèges administratifs
     */
    public boolean aPrivilegesAdmin() {
        return isAdmin() || isSecretaire();
    }
    
    /**
     * Vérifie si l'utilisateur peut se connecter
     */
    public boolean peutSeConnecter() {
        return this.actif;
    }
    
    /**
     * Met à jour la dernière connexion
     */
    public void mettreAJourConnexion() {
        this.dernierConnexion = LocalDateTime.now();
    }
    
    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                ", actif=" + actif +
                ", dateCreation=" + dateCreation +
                ", dernierConnexion=" + dernierConnexion +
                ", etudiantId=" + etudiantId +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Utilisateur that = (Utilisateur) obj;
        return id == that.id;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}