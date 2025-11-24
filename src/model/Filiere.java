package model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entité représentant une filière d'études
 */
public class Filiere {
    private Integer id;
    private String nom;
    private String code;
    private Integer idDepartement;
    private Integer niveauMin;
    private Integer niveauMax;
    private LocalDateTime createdAt;
    
    // Relations
    private Departement departement;
    private NiveauEtude niveauEtudeMin;
    private NiveauEtude niveauEtudeMax;
    
    // Constructeurs
    public Filiere() {}
    
    public Filiere(String nom, String code, Integer idDepartement, Integer niveauMin, Integer niveauMax) {
        this.nom = nom;
        this.code = code;
        this.idDepartement = idDepartement;
        this.niveauMin = niveauMin;
        this.niveauMax = niveauMax;
    }
    
    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public Integer getIdDepartement() { return idDepartement; }
    public void setIdDepartement(Integer idDepartement) { this.idDepartement = idDepartement; }
    
    public Integer getNiveauMin() { return niveauMin; }
    public void setNiveauMin(Integer niveauMin) { this.niveauMin = niveauMin; }
    
    public Integer getNiveauMax() { return niveauMax; }
    public void setNiveauMax(Integer niveauMax) { this.niveauMax = niveauMax; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    // Relations
    public Departement getDepartement() { return departement; }
    public void setDepartement(Departement departement) { this.departement = departement; }
    
    public NiveauEtude getNiveauEtudeMin() { return niveauEtudeMin; }
    public void setNiveauEtudeMin(NiveauEtude niveauEtudeMin) { this.niveauEtudeMin = niveauEtudeMin; }
    
    public NiveauEtude getNiveauEtudeMax() { return niveauEtudeMax; }
    public void setNiveauEtudeMax(NiveauEtude niveauEtudeMax) { this.niveauEtudeMax = niveauEtudeMax; }
    
    // Méthodes utilitaires
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Filiere filiere = (Filiere) o;
        return Objects.equals(code, filiere.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
    
    @Override
    public String toString() {
        return String.format("Filiere{code='%s', nom='%s', departement='%s'}", 
                           code, nom, departement != null ? departement.getNom() : "N/A");
    }
    
    /**
     * Vérifie si un niveau d'étude est compatible avec cette filière
     */
    public boolean accepteNiveau(NiveauEtude niveau) {
        return niveau.getOrdreProgression() >= niveauMin && 
               niveau.getOrdreProgression() <= niveauMax;
    }
}