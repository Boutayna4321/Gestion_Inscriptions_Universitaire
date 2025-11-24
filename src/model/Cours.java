package model;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.DayOfWeek;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Entité représentant un cours
 */
public class Cours {
    
    public enum TypeCours {
        OBLIGATOIRE("obligatoire"),
        OPTIONNEL("optionnel"),
        LIBRE("libre");
        
        private final String value;
        
        TypeCours(String value) {
            this.value = value;
        }
        
        public String getValue() { return value; }
        
        public static TypeCours fromString(String value) {
            for (TypeCours t : TypeCours.values()) {
                if (t.value.equals(value)) {
                    return t;
                }
            }
            return OBLIGATOIRE;
        }
    }
    
    public enum ModeEvaluation {
        CONTROLE_CONTINU("controle_continu"),
        EXAMEN_FINAL("examen_final"),
        MIXTE("mixte");
        
        private final String value;
        
        ModeEvaluation(String value) {
            this.value = value;
        }
        
        public String getValue() { return value; }
        
        public static ModeEvaluation fromString(String value) {
            for (ModeEvaluation m : ModeEvaluation.values()) {
                if (m.value.equals(value)) {
                    return m;
                }
            }
            return MIXTE;
        }
    }
    
    private Integer id;
    private String code;
    private String titre;
    private String description;
    private Integer idEnseignantResponsable;
    private Integer idPeriodeAcademique;
    private Integer idNiveauRequis;
    private Integer credits;
    private Integer heuresCours;
    private Integer heuresTd;
    private Integer heuresTp;
    private Integer capaciteMaximale;
    private Integer capaciteTd;
    private BigDecimal coefficient;
    private TypeCours typeCours;
    private ModeEvaluation modeEvaluation;
    private String lieu;
    private String jourSemaine;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private Boolean actif;
    private LocalDateTime dateOuvertureInscriptions;
    private LocalDateTime dateFermetureInscriptions;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Relations
    private Enseignant enseignantResponsable;
    private NiveauEtude niveauRequis;
    
    // Constructeurs
    public Cours() {
        this.typeCours = TypeCours.OBLIGATOIRE;
        this.modeEvaluation = ModeEvaluation.MIXTE;
        this.coefficient = BigDecimal.ONE;
        this.heuresCours = 0;
        this.heuresTd = 0;
        this.heuresTp = 0;
        this.actif = true;
    }
    
    public Cours(String code, String titre, Integer idEnseignantResponsable, Integer credits, Integer capaciteMaximale) {
        this();
        this.code = code;
        this.titre = titre;
        this.idEnseignantResponsable = idEnseignantResponsable;
        this.credits = credits;
        this.capaciteMaximale = capaciteMaximale;
    }
    
    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getIdEnseignantResponsable() { return idEnseignantResponsable; }
    public void setIdEnseignantResponsable(Integer idEnseignantResponsable) { this.idEnseignantResponsable = idEnseignantResponsable; }
    
    public Integer getIdPeriodeAcademique() { return idPeriodeAcademique; }
    public void setIdPeriodeAcademique(Integer idPeriodeAcademique) { this.idPeriodeAcademique = idPeriodeAcademique; }
    
    public Integer getIdNiveauRequis() { return idNiveauRequis; }
    public void setIdNiveauRequis(Integer idNiveauRequis) { this.idNiveauRequis = idNiveauRequis; }
    
    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }
    
    public Integer getHeuresCours() { return heuresCours; }
    public void setHeuresCours(Integer heuresCours) { this.heuresCours = heuresCours; }
    
    public Integer getHeuresTd() { return heuresTd; }
    public void setHeuresTd(Integer heuresTd) { this.heuresTd = heuresTd; }
    
    public Integer getHeuresTp() { return heuresTp; }
    public void setHeuresTp(Integer heuresTp) { this.heuresTp = heuresTp; }
    
    public Integer getCapaciteMaximale() { return capaciteMaximale; }
    public void setCapaciteMaximale(Integer capaciteMaximale) { this.capaciteMaximale = capaciteMaximale; }
    
    public Integer getCapaciteTd() { return capaciteTd; }
    public void setCapaciteTd(Integer capaciteTd) { this.capaciteTd = capaciteTd; }
    
    public BigDecimal getCoefficient() { return coefficient; }
    public void setCoefficient(BigDecimal coefficient) { this.coefficient = coefficient; }
    
    public TypeCours getTypeCours() { return typeCours; }
    public void setTypeCours(TypeCours typeCours) { this.typeCours = typeCours; }
    
    public ModeEvaluation getModeEvaluation() { return modeEvaluation; }
    public void setModeEvaluation(ModeEvaluation modeEvaluation) { this.modeEvaluation = modeEvaluation; }
    
    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }
    
    public String getJourSemaine() { return jourSemaine; }
    public void setJourSemaine(String jourSemaine) { this.jourSemaine = jourSemaine; }
    
    public LocalTime getHeureDebut() { return heureDebut; }
    public void setHeureDebut(LocalTime heureDebut) { this.heureDebut = heureDebut; }
    
    public LocalTime getHeureFin() { return heureFin; }
    public void setHeureFin(LocalTime heureFin) { this.heureFin = heureFin; }
    
    public Boolean getActif() { return actif; }
    public void setActif(Boolean actif) { this.actif = actif; }
    
    public LocalDateTime getDateOuvertureInscriptions() { return dateOuvertureInscriptions; }
    public void setDateOuvertureInscriptions(LocalDateTime dateOuvertureInscriptions) { this.dateOuvertureInscriptions = dateOuvertureInscriptions; }
    
    public LocalDateTime getDateFermetureInscriptions() { return dateFermetureInscriptions; }
    public void setDateFermetureInscriptions(LocalDateTime dateFermetureInscriptions) { this.dateFermetureInscriptions = dateFermetureInscriptions; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    // Relations
    public Enseignant getEnseignantResponsable() { return enseignantResponsable; }
    public void setEnseignantResponsable(Enseignant enseignantResponsable) { this.enseignantResponsable = enseignantResponsable; }
    
    public NiveauEtude getNiveauRequis() { return niveauRequis; }
    public void setNiveauRequis(NiveauEtude niveauRequis) { this.niveauRequis = niveauRequis; }
    
    // Méthodes utilitaires
    /**
     * Calcule le nombre total d'heures du cours
     */
    public int getTotalHeures() {
        return (heuresCours != null ? heuresCours : 0) + 
               (heuresTd != null ? heuresTd : 0) + 
               (heuresTp != null ? heuresTp : 0);
    }
    
    /**
     * Vérifie si les inscriptions sont ouvertes
     */
    public boolean inscriptionsOuvertes() {
        LocalDateTime maintenant = LocalDateTime.now();
        return (dateOuvertureInscriptions == null || maintenant.isAfter(dateOuvertureInscriptions)) &&
               (dateFermetureInscriptions == null || maintenant.isBefore(dateFermetureInscriptions));
    }
    
    /**
     * Vérifie si il y a un conflit d'horaire avec un autre cours
     */
    public boolean conflitHoraire(Cours autreCours) {
        if (this.jourSemaine == null || autreCours.jourSemaine == null ||
            !this.jourSemaine.equals(autreCours.jourSemaine)) {
            return false;
        }
        
        if (this.heureDebut == null || this.heureFin == null ||
            autreCours.heureDebut == null || autreCours.heureFin == null) {
            return false;
        }
        
        return !(this.heureFin.isBefore(autreCours.heureDebut) || 
                this.heureDebut.isAfter(autreCours.heureFin));
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cours cours = (Cours) o;
        return Objects.equals(code, cours.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
    
    @Override
    public String toString() {
        return String.format("Cours{code='%s', titre='%s', credits=%d, enseignant='%s'}", 
                           code, titre, credits,
                           enseignantResponsable != null ? enseignantResponsable.getNomComplet() : "N/A");
    }
}