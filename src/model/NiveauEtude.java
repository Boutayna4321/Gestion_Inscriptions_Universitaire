package model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entité représentant un niveau d'étude (L1, L2, L3, M1, M2)
 */
public class NiveauEtude {
    private Integer id;
    private String code;
    private String libelle;
    private Integer ordreProgression;
    private Integer creditsRequis;
    private LocalDateTime createdAt;
    
    // Constructeurs
    public NiveauEtude() {}
    
    public NiveauEtude(String code, String libelle, Integer ordreProgression, Integer creditsRequis) {
        this.code = code;
        this.libelle = libelle;
        this.ordreProgression = ordreProgression;
        this.creditsRequis = creditsRequis;
    }
    
    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    
    public Integer getOrdreProgression() { return ordreProgression; }
    public void setOrdreProgression(Integer ordreProgression) { this.ordreProgression = ordreProgression; }
    
    public Integer getCreditsRequis() { return creditsRequis; }
    public void setCreditsRequis(Integer creditsRequis) { this.creditsRequis = creditsRequis; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    // Méthodes utilitaires
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NiveauEtude that = (NiveauEtude) o;
        return Objects.equals(code, that.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
    
    @Override
    public String toString() {
        return String.format("NiveauEtude{code='%s', libelle='%s', ordre=%d}", 
                           code, libelle, ordreProgression);
    }
    
    /**
     * Vérifie si ce niveau permet l'accès à un autre niveau
     */
    public boolean peutAccederA(NiveauEtude autre) {
        return this.ordreProgression >= autre.ordreProgression;
    }
}