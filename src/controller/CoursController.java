package controller;

import java.util.List;
import java.util.regex.Pattern;
import dao.CoursDAO;
import dao.EnseignantDAO;
import model.Cours;
import model.Enseignant;

public class CoursController {
    
    private CoursDAO coursDAO;
    private EnseignantDAO enseignantDAO;
    
    public CoursController() {
        this.coursDAO = new CoursDAO();
        this.enseignantDAO = new EnseignantDAO();
    }
    
    // Ajouter un nouveau cours avec validation
    public String ajouterCours(String titre, String code, String anneeAcademique, 
                              String semestre, String nbCredits, String capaciteMaximale, 
                              String idEnseignant) {
        
        // Validation des données
        String validationError = validerDonneesCours(titre, code, anneeAcademique, 
                                                   semestre, nbCredits, capaciteMaximale, idEnseignant);
        if (validationError != null) {
            return validationError;
        }
        
        // Vérifier si le code du cours existe déjà
        if (coursDAO.codeCoursExiste(code)) {
            return "Erreur : Le code du cours '" + code + "' existe déjà.";
        }
        
        // Vérifier si l'enseignant existe
        int enseignantId = Integer.parseInt(idEnseignant);
        Enseignant enseignant = enseignantDAO.getEnseignantById(enseignantId);
        if (enseignant == null) {
            return "Erreur : L'enseignant avec l'ID " + enseignantId + " n'existe pas.";
        }
        
        try {
            Cours cours = new Cours(
                0, // L'ID sera généré automatiquement par la base de données
                titre.trim(),
                code.trim().toUpperCase(),
                anneeAcademique.trim(),
                semestre.trim(),
                Integer.parseInt(nbCredits),
                Integer.parseInt(capaciteMaximale),
                enseignantId
            );
            
            boolean success = coursDAO.ajouterCours(cours);
            
            if (success) {
                return "Cours ajouté avec succès !";
            } else {
                return "Erreur lors de l'ajout du cours.";
            }
            
        } catch (Exception e) {
            return "Erreur : " + e.getMessage();
        }
    }
    
    // Modifier un cours existant
    public String modifierCours(String id, String titre, String code, String anneeAcademique, 
                               String semestre, String nbCredits, String capaciteMaximale, 
                               String idEnseignant) {
        
        // Validation de l'ID
        if (id == null || id.trim().isEmpty()) {
            return "Erreur : ID du cours requis.";
        }
        
        int coursId;
        try {
            coursId = Integer.parseInt(id.trim());
        } catch (NumberFormatException e) {
            return "Erreur : ID du cours invalide.";
        }
        
        // Vérifier si le cours existe
        Cours coursExistant = coursDAO.getCoursById(coursId);
        if (coursExistant == null) {
            return "Erreur : Le cours avec l'ID " + coursId + " n'existe pas.";
        }
        
        // Validation des données
        String validationError = validerDonneesCours(titre, code, anneeAcademique, 
                                                   semestre, nbCredits, capaciteMaximale, idEnseignant);
        if (validationError != null) {
            return validationError;
        }
        
        // Vérifier si le code du cours existe déjà (sauf pour ce cours)
        if (!code.trim().equalsIgnoreCase(coursExistant.getCode()) && coursDAO.codeCoursExiste(code.trim())) {
            return "Erreur : Le code du cours '" + code + "' existe déjà.";
        }
        
        // Vérifier si l'enseignant existe
        int enseignantId = Integer.parseInt(idEnseignant);
        Enseignant enseignant = enseignantDAO.getEnseignantById(enseignantId);
        if (enseignant == null) {
            return "Erreur : L'enseignant avec l'ID " + enseignantId + " n'existe pas.";
        }
        
        try {
            Cours cours = new Cours(
                coursId,
                titre.trim(),
                code.trim().toUpperCase(),
                anneeAcademique.trim(),
                semestre.trim(),
                Integer.parseInt(nbCredits),
                Integer.parseInt(capaciteMaximale),
                enseignantId
            );
            
            boolean success = coursDAO.modifierCours(cours);
            
            if (success) {
                return "Cours modifié avec succès !";
            } else {
                return "Erreur lors de la modification du cours.";
            }
            
        } catch (Exception e) {
            return "Erreur : " + e.getMessage();
        }
    }
    
    // Supprimer un cours
    public String supprimerCours(int id) {
        // Vérifier si le cours existe
        Cours cours = coursDAO.getCoursById(id);
        if (cours == null) {
            return "Erreur : Le cours avec l'ID " + id + " n'existe pas.";
        }
        
        // Vérifier s'il y a des inscriptions pour ce cours
        int nombreInscriptions = coursDAO.getNombreInscriptions(id);
        if (nombreInscriptions > 0) {
            return "Erreur : Impossible de supprimer le cours car " + nombreInscriptions + 
                   " étudiant(s) y sont inscrits. Veuillez d'abord désinscrire tous les étudiants.";
        }
        
        boolean success = coursDAO.supprimerCours(id);
        
        if (success) {
            return "Cours supprimé avec succès !";
        } else {
            return "Erreur lors de la suppression du cours.";
        }
    }
    
    // Récupérer tous les cours
    public List<Cours> getAllCours() {
        return coursDAO.getAllCours();
    }
    
    // Récupérer un cours par ID
    public Cours getCoursById(int id) {
        return coursDAO.getCoursById(id);
    }
    
    // Rechercher des cours
    public List<Cours> rechercherCours(String critere, String valeur) {
        if (valeur == null || valeur.trim().isEmpty()) {
            return getAllCours();
        }
        
        switch (critere.toLowerCase()) {
            case "titre":
                return coursDAO.rechercherCoursParTitre(valeur.trim());
            case "code":
                return coursDAO.rechercherCoursParCode(valeur.trim());
            case "enseignant":
                try {
                    int idEnseignant = Integer.parseInt(valeur.trim());
                    return coursDAO.getCoursParEnseignant(idEnseignant);
                } catch (NumberFormatException e) {
                    return null;
                }
            case "semestre":
                return coursDAO.getCoursBySemestre(valeur.trim());
            default:
                return getAllCours();
        }
    }
    
    // Récupérer les cours par enseignant
    public List<Cours> getCoursParEnseignant(int idEnseignant) {
        return coursDAO.getCoursParEnseignant(idEnseignant);
    }
    
    // Récupérer les cours par semestre
    public List<Cours> getCoursBySemestre(String semestre) {
        return coursDAO.getCoursBySemestre(semestre);
    }
    
    // Vérifier la disponibilité d'un cours
    public boolean coursADeLaPlace(int idCours) {
        return coursDAO.coursADeLaPlace(idCours);
    }
    
    // Obtenir le taux de remplissage d'un cours
    public double getTauxRemplissage(int idCours) {
        Cours cours = coursDAO.getCoursById(idCours);
        if (cours == null || cours.getCapaciteMaximale() == 0) {
            return 0.0;
        }
        
        int nombreInscriptions = coursDAO.getNombreInscriptions(idCours);
        return (double) nombreInscriptions / cours.getCapaciteMaximale() * 100;
    }
    
    // Obtenir les informations complètes d'un cours avec l'enseignant
    public String getInfoCompleteCours(int idCours) {
        Cours cours = coursDAO.getCoursById(idCours);
        if (cours == null) {
            return "Cours non trouvé.";
        }
        
        Enseignant enseignant = enseignantDAO.getEnseignantById(cours.getIdEnseignant());
        String nomEnseignant = (enseignant != null) ? 
            enseignant.getPrenom() + " " + enseignant.getNom() : "Enseignant non assigné";
        
        int nombreInscriptions = coursDAO.getNombreInscriptions(idCours);
        double tauxRemplissage = getTauxRemplissage(idCours);
        
        return String.format(
            "Cours: %s (%s)\n" +
            "Année: %s - Semestre: %s\n" +
            "Crédits: %d\n" +
            "Enseignant: %s\n" +
            "Inscriptions: %d/%d (%.1f%%)",
            cours.getTitre(), cours.getCode(),
            cours.getAnneeAcademique(), cours.getSemestre(),
            cours.getNbCredits(),
            nomEnseignant,
            nombreInscriptions, cours.getCapaciteMaximale(), tauxRemplissage
        );
    }
    
    // Validation des données d'entrée
    private String validerDonneesCours(String titre, String code, String anneeAcademique, 
                                      String semestre, String nbCredits, String capaciteMaximale, 
                                      String idEnseignant) {
        
        // Validation du titre
        if (titre == null || titre.trim().isEmpty()) {
            return "Erreur : Le titre du cours est requis.";
        }
        if (titre.trim().length() < 3) {
            return "Erreur : Le titre du cours doit contenir au moins 3 caractères.";
        }
        if (titre.trim().length() > 100) {
            return "Erreur : Le titre du cours ne peut pas dépasser 100 caractères.";
        }
        
        // Validation du code
        if (code == null || code.trim().isEmpty()) {
            return "Erreur : Le code du cours est requis.";
        }
        if (!Pattern.matches("^[A-Z0-9]{3,10}$", code.trim().toUpperCase())) {
            return "Erreur : Le code du cours doit contenir 3 à 10 caractères alphanumériques.";
        }
        
        // Validation de l'année académique
        if (anneeAcademique == null || anneeAcademique.trim().isEmpty()) {
            return "Erreur : L'année académique est requise.";
        }
        if (!Pattern.matches("^\\d{4}-\\d{4}$", anneeAcademique.trim())) {
            return "Erreur : L'année académique doit être au format YYYY-YYYY (ex: 2023-2024).";
        }
        
        // Validation du semestre
        if (semestre == null || semestre.trim().isEmpty()) {
            return "Erreur : Le semestre est requis.";
        }
        String semestreNorm = semestre.trim().toUpperCase();
        if (!semestreNorm.equals("S1") && !semestreNorm.equals("S2") && 
            !semestreNorm.equals("S3") && !semestreNorm.equals("S4") &&
            !semestreNorm.equals("S5") && !semestreNorm.equals("S6")) {
            return "Erreur : Le semestre doit être S1, S2, S3, S4, S5 ou S6.";
        }
        
        // Validation du nombre de crédits
        if (nbCredits == null || nbCredits.trim().isEmpty()) {
            return "Erreur : Le nombre de crédits est requis.";
        }
        try {
            int credits = Integer.parseInt(nbCredits.trim());
            if (credits < 1 || credits > 10) {
                return "Erreur : Le nombre de crédits doit être entre 1 et 10.";
            }
        } catch (NumberFormatException e) {
            return "Erreur : Le nombre de crédits doit être un nombre entier.";
        }
        
        // Validation de la capacité maximale
        if (capaciteMaximale == null || capaciteMaximale.trim().isEmpty()) {
            return "Erreur : La capacité maximale est requise.";
        }
        try {
            int capacite = Integer.parseInt(capaciteMaximale.trim());
            if (capacite < 1 || capacite > 500) {
                return "Erreur : La capacité maximale doit être entre 1 et 500.";
            }
        } catch (NumberFormatException e) {
            return "Erreur : La capacité maximale doit être un nombre entier.";
        }
        
        // Validation de l'ID enseignant
        if (idEnseignant == null || idEnseignant.trim().isEmpty()) {
            return "Erreur : L'ID de l'enseignant est requis.";
        }
        try {
            Integer.parseInt(idEnseignant.trim());
        } catch (NumberFormatException e) {
            return "Erreur : L'ID de l'enseignant doit être un nombre entier.";
        }
        
        return null; // Pas d'erreur
    }
    
    // Méthode utilitaire pour formater l'affichage d'un cours
    public String formatCours(Cours cours) {
        if (cours == null) {
            return "Cours non disponible";
        }
        
        Enseignant enseignant = enseignantDAO.getEnseignantById(cours.getIdEnseignant());
        String nomEnseignant = (enseignant != null) ? 
            enseignant.getPrenom() + " " + enseignant.getNom() : "Non assigné";
        
        return String.format("%s (%s) - %s %s - %d crédits - Prof: %s",
            cours.getTitre(),
            cours.getCode(),
            cours.getAnneeAcademique(),
            cours.getSemestre(),
            cours.getNbCredits(),
            nomEnseignant
        );
    }
    /**
     * Obtenir le nombre total de cours (version optimisée)
     * @return le nombre total de cours dans la base de données
     */
    public int obtenirNombreTotalCours() {
        try {
            return coursDAO.countAllCours();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}