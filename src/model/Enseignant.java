package model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entité représentant un enseignant
 */
public class Enseignant {
    
    public enum Statut {
        PERMANENT("permanent"),
        VACATAIRE("vacataire"), 
        INVITE("invite");
        
        private final String value;
        
        Statut(String value) {
            this.value = value;
        }
        
        public String getValue() { return value; }
        
        public static Statut fromString(String value) {
            for (Statut s : Statut.values()) {
                if (s.value.equals(value)) {
                    return s;
                }
            }
            return PERMANENT; // Valeur par défaut
        }
    }
    
    private Integer id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private Integer idDepartement;
    private Statut statut;
    private Integer maxHeuresSemestre;
    private Boolean actif;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Relations
    private Departement departement;
    
    // Constructeurs
    public Enseignant() {
        this.statut = Statut.PERMANENT;
        this.maxHeuresSemestre = 200;
        this.actif = true;
    }
    
    public Enseignant(String nom, String prenom, String email, Integer idDepartement) {
        this();
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.idDepartement = idDepartement;
    }
    
    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    
    public Integer getIdDepartement() { return idDepartement; }
    public void setIdDepartement(Integer idDepartement) { this.idDepartement = idDepartement; }
    
    public Statut getStatut() { return statut; }
    public void setStatut(Statut statut) { this.statut = statut; }
    
    public Integer getMaxHeuresSemestre() { return maxHeuresSemestre; }
    public void setMaxHeuresSemestre(Integer maxHeuresSemestre) { this.maxHeuresSemestre = maxHeuresSemestre; }
    
    public Boolean getActif() { return actif; }
    public void setActif(Boolean actif) { this.actif = actif; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    // Relations
    public Departement getDepartement() { return departement; }
    public void setDepartement(Departement departement) { this.departement = departement; }
    
    // Méthodes utilitaires
    /**
     * Retourne le nom complet de l'enseignant
     */
    public String getNomComplet() {
        return prenom + " " + nom;
    }
    
    /**
     * Vérifie si l'enseignant peut prendre en charge des heures supplémentaires
     */
    public boolean peutPrendreHeuresSupplementaires(int heuresActuelles, int heuresSupplementaires) {
        return (heuresActuelles + heuresSupplementaires) <= maxHeuresSemestre;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Enseignant that = (Enseignant) o;
        return Objects.equals(email, that.email);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
    
    @Override
    public String toString() {
        return String.format("Enseignant{nom='%s', prenom='%s', email='%s', statut='%s', departement='%s'}", 
                           nom, prenom, email, statut.getValue(),
                           departement != null ? departement.getNom() : "N/A");
    }
}