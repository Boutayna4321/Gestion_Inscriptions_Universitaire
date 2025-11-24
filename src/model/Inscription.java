package model;

import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Entité représentant une inscription d'étudiant à un cours
 */
public class Inscription {
    
    public enum Statut {
        EN_ATTENTE("en_attente"),
        VALIDEE("validee"),
        REJETEE("rejetee"),
        ANNULEE("annulee"),
        LISTE_ATTENTE("liste_attente");
        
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
            return EN_ATTENTE;
        }
    }
    
    public enum StatutAcademique {
        INSCRIT("inscrit"),
        PRESENT("present"),
        ABSENT("absent"),
        DEFAILLANT("defaillant");
        
        private final String value;
        
        StatutAcademique(String value) {
            this.value = value;
        }
        
        public String getValue() { return value; }
        
        public static StatutAcademique fromString(String value) {
            for (StatutAcademique s : StatutAcademique.values()) {
                if (s.value.equals(value)) {
                    return s;
                }
            }
            return INSCRIT;
        }
    }
    
    private Integer id;
    private Integer idEtudiant;
    private Integer idCours;
    private Statut statut;
    private LocalDateTime dateInscription;
    private LocalDateTime dateValidation;
    private LocalDateTime dateModification;
    private Integer idValidateur;
    private String motifRejet;
    private Integer priorite;
    private String notesAdmin;
    
    // Champs pour le suivi académique
    private BigDecimal noteFinale;
    private BigDecimal noteCc;
    private BigDecimal noteExamen;
    private StatutAcademique statutAcademique;
    private LocalDateTime createdAt;
    
    // Relations
    private Etudiant etudiant;
    private Cours cours;
    
    // Constructeurs
    public Inscription() {
        this.statut = Statut.EN_ATTENTE;
        this.statutAcademique = StatutAcademique.INSCRIT;
        this.priorite = 0;
        this.dateInscription = LocalDateTime.now();
    }
    
    public Inscription(Integer idEtudiant, Integer idCours) {
        this();
        this.idEtudiant = idEtudiant;
        this.idCours = idCours;
    }
    
    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public Integer getIdEtudiant() { return idEtudiant; }
    public void setIdEtudiant(Integer idEtudiant) { this.idEtudiant = idEtudiant; }
    
    public Integer getIdCours() { return idCours; }
    public void setIdCours(Integer idCours) { this.idCours = idCours; }
    
    public Statut getStatut() { return statut; }
    public void setStatut(Statut statut) { this.statut = statut; }
    
    public LocalDateTime getDateInscription() { return dateInscription; }
    public void setDateInscription(LocalDateTime dateInscription) { this.dateInscription = dateInscription; }
    
    public LocalDateTime getDateValidation() { return dateValidation; }
    public void setDateValidation(LocalDateTime dateValidation) { this.dateValidation = dateValidation; }
    
    public LocalDateTime getDateModification() { return dateModification; }
    public void setDateModification(LocalDateTime dateModification) { this.dateModification = dateModification; }
    
    public Integer getIdValidateur() { return idValidateur; }
    public void setIdValidateur(Integer idValidateur) { this.idValidateur = idValidateur; }
    
    public String getMotifRejet() { return motifRejet; }
    public void setMotifRejet(String motifRejet) { this.motifRejet = motifRejet; }
    
    public Integer getPriorite() { return priorite; }
    public void setPriorite(Integer priorite) { this.priorite = priorite; }
    
    public String getNotesAdmin() { return notesAdmin; }
    public void setNotesAdmin(String notesAdmin) { this.notesAdmin = notesAdmin; }
    
    public BigDecimal getNoteFinale() { return noteFinale; }
    public void setNoteFinale(BigDecimal noteFinale) { this.noteFinale = noteFinale; }
    
    public BigDecimal getNoteCc() { return noteCc; }
    public void setNoteCc(BigDecimal noteCc) { this.noteCc = noteCc; }
    
    public BigDecimal getNoteExamen() { return noteExamen; }
    public void setNoteExamen(BigDecimal noteExamen) { this.noteExamen = noteExamen; }
    
    public StatutAcademique getStatutAcademique() { return statutAcademique; }
    public void setStatutAcademique(StatutAcademique statutAcademique) { this.statutAcademique = statutAcademique; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    // Relations
    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }
    
    public Cours getCours() { return cours; }
    public void setCours(Cours cours) { this.cours = cours; }
    
    // Méthodes utilitaires
    /**
     * Vérifie si l'inscription est validée
     */
    public boolean estValidee() {
        return Statut.VALIDEE.equals(this.statut);
    }
    
    /**
     * Vérifie si l'étudiant a réussi le cours (note >= 10)
     */
    public boolean aReussi() {
        return noteFinale != null && noteFinale.compareTo(BigDecimal.valueOf(10)) >= 0;
    }
    
    /**
     * Calcule la note finale selon le mode d'évaluation du cours
     */
    public void calculerNoteFinale() {
        if (cours != null && noteCc != null && noteExamen != null) {
            switch (cours.getModeEvaluation()) {
                case CONTROLE_CONTINU:
                    noteFinale = noteCc;
                    break;
                case EXAMEN_FINAL:
                    noteFinale = noteExamen;
                    break;
                case MIXTE:
                    // 40% CC + 60% Examen
                    noteFinale = noteCc.multiply(BigDecimal.valueOf(0.4))
                                     .add(noteExamen.multiply(BigDecimal.valueOf(0.6)));
                    break;
            }
        }
    }
    
    /**
     * Valide l'inscription
     */
    public void valider(Integer idValidateur) {
        this.statut = Statut.VALIDEE;
        this.idValidateur = idValidateur;
        this.dateValidation = LocalDateTime.now();
        this.dateModification = LocalDateTime.now();
    }
    
    /**
     * Rejette l'inscription
     */
    public void rejeter(Integer idValidateur, String motif) {
        this.statut = Statut.REJETEE;
        this.idValidateur = idValidateur;
        this.motifRejet = motif;
        this.dateModification = LocalDateTime.now();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Inscription that = (Inscription) o;
        return Objects.equals(idEtudiant, that.idEtudiant) && 
               Objects.equals(idCours, that.idCours);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(idEtudiant, idCours);
    }
    
    @Override
    public String toString() {
        return String.format("Inscription{etudiant='%s', cours='%s', statut='%s'}", 
                           etudiant != null ? etudiant.getNomComplet() : "N/A",
                           cours != null ? cours.getTitre() : "N/A",
                           statut.getValue());
    }
}