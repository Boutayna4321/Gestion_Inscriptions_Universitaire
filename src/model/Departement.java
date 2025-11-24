package model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entité représentant un département universitaire
 */
public class Departement {
    private Integer id;
    private String nom;
    private String code;
    private String responsable;
    private LocalDateTime createdAt;
    
    // Constructeurs
    public Departement() {}
    
    public Departement(String nom, String code, String responsable) {
        this.nom = nom;
        this.code = code;
        this.responsable = responsable;
    }
    
    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    // Méthodes utilitaires
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Departement that = (Departement) o;
        return Objects.equals(code, that.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
    
    @Override
    public String toString() {
        return String.format("Departement{code='%s', nom='%s', responsable='%s'}", 
                           code, nom, responsable);
    }
}