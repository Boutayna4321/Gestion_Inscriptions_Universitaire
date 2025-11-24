package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Entité représentant un étudiant
 */
public class Etudiant {
    private Integer id;
    private String nom;
    private String prenom;
    private String cne;
    private String email;
    private String telephone;
    private LocalDate dateNaissance;
    private String lieuNaissance;
    private Integer idNiveauEtude;
    private Integer idFiliere;
    private Integer anneeEntree;
    private Integer creditsAcquis;
    private BigDecimal moyenneGenerale;
    private Boolean actif;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Relations
    private NiveauEtude niveauEtude;
    private Filiere filiere;
    
    // Constructeurs
    public Etudiant() {
        this.actif = true;
        this.creditsAcquis = 0;
    }
    
    public Etudiant(String nom, String prenom, String cne, String email, LocalDate dateNaissance) {
        this();
        this.nom = nom;
        this.prenom = prenom;
        this.cne = cne;
        this.email = email;
        this.dateNaissance = dateNaissance;
    }
    
    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    
    public String getCne() { return cne; }
    public void setCne(String cne) { this.cne = cne; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    
    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }
    
    public String getLieuNaissance() { return lieuNaissance; }
    public void setLieuNaissance(String lieuNaissance) { this.lieuNaissance = lieuNaissance; }
    
    public Integer getIdNiveauEtude() { return idNiveauEtude; }
    public void setIdNiveauEtude(Integer idNiveauEtude) { this.idNiveauEtude = idNiveauEtude; }
    
    public Integer getIdFiliere() { return idFiliere; }
    public void setIdFiliere(Integer idFiliere) { this.idFiliere = idFiliere; }
    
    public Integer getAnneeEntree() { return anneeEntree; }
    public void setAnneeEntree(Integer anneeEntree) { this.anneeEntree = anneeEntree; }
    
    public Integer getCreditsAcquis() { return creditsAcquis; }
    public void setCreditsAcquis(Integer creditsAcquis) { this.creditsAcquis = creditsAcquis; }
    
    public BigDecimal getMoyenneGenerale() { return moyenneGenerale; }
    public void setMoyenneGenerale(BigDecimal moyenneGenerale) { this.moyenneGenerale = moyenneGenerale; }
    
    public Boolean getActif() { return actif; }
    public void setActif(Boolean actif) { this.actif = actif; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    // Relations
    public NiveauEtude getNiveauEtude() { return niveauEtude; }
    public void setNiveauEtude(NiveauEtude niveauEtude) { this.niveauEtude = niveauEtude; }
    
    public Filiere getFiliere() { return filiere; }
    public void setFiliere(Filiere filiere) { this.filiere = filiere; }
    
    // Méthodes utilitaires
    /**
     * Calcule l'âge de l'étudiant
     */
    public int getAge() {
        if (dateNaissance == null) return 0;
        return Period.between(dateNaissance, LocalDate.now()).getYears();
    }
    
    /**
     * Retourne le nom complet de l'étudiant
     */
    public String getNomComplet() {
        return prenom + " " + nom;
    }
    
    /**
     * Vérifie si l'étudiant a l'âge minimum requis (18 ans)
     */
    public boolean aAgeMinimum() {
        return getAge() >= 18;
    }
    
    /**
     * Vérifie si l'étudiant peut accéder à un niveau d'étude donné
     */
    public boolean peutAccederAuNiveau(NiveauEtude niveau) {
        if (this.niveauEtude == null || niveau == null) return false;
        return this.niveauEtude.peutAccederA(niveau);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Etudiant etudiant = (Etudiant) o;
        return Objects.equals(cne, etudiant.cne);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(cne);
    }
    
    @Override
    public String toString() {
        return String.format("Etudiant{cne='%s', nom='%s', prenom='%s', email='%s', niveau='%s'}", 
                           cne, nom, prenom, email, 
                           niveauEtude != null ? niveauEtude.getCode() : "N/A");
    }
}