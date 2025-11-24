package controller;

import dao.EtudiantDAO;
import model.Etudiant;

import javax.swing.*;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class EtudiantController {
    
    private EtudiantDAO etudiantDAO;
    
    public EtudiantController() {
        this.etudiantDAO = new EtudiantDAO();
    }
    
    // 1. Ajouter un étudiant avec validation
    public boolean ajouterEtudiant(String nom, String prenom, String cne, String email, 
                                 String niveauEtude, String dateNaissance, String filiere) {
        
        // Validation des données
        if (!validerDonnees(nom, prenom, cne, email, niveauEtude, dateNaissance, filiere)) {
            return false;
        }
        
        // Créer l'objet Etudiant
        Etudiant etudiant = new Etudiant(0, nom, prenom, cne, email, niveauEtude, dateNaissance, filiere);
        
        try {
            // Appeler le DAO pour ajouter l'étudiant
            boolean succes = etudiantDAO.addEtudiant(etudiant);
            
            if (succes) {
                JOptionPane.showMessageDialog(null, "Étudiant ajouté avec succès!", 
                                            "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout de l'étudiant!", 
                                            "Erreur", JOptionPane.ERROR_MESSAGE);
            }
            
            return succes;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout: " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    // 2. Modifier un étudiant
    public boolean modifierEtudiant(int id, String nom, String prenom, String cne, String email, 
            String niveauEtude, String dateNaissance, String filiere) {
        
        // Validation des données (en mode modification)
        if (!validerDonneesModification(id, nom, prenom, cne, email, niveauEtude, dateNaissance, filiere)) {
            return false;
        }
        
        // Créer l'objet Etudiant avec l'ID
        Etudiant etudiant = new Etudiant(id, nom, prenom, cne, email, niveauEtude, dateNaissance, filiere);
        
        try {
            // Appeler le DAO pour modifier l'étudiant
            boolean succes = etudiantDAO.updateEtudiant(etudiant);
            
            if (succes) {
                JOptionPane.showMessageDialog(null, "Étudiant modifié avec succès!", 
                                            "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Erreur lors de la modification de l'étudiant!", 
                                            "Erreur", JOptionPane.ERROR_MESSAGE);
            }
            
            return succes;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la modification: " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    // 3. Supprimer un étudiant avec confirmation
    public boolean supprimerEtudiant(int id) {
        // Demander confirmation
        int confirmation = JOptionPane.showConfirmDialog(null, 
            "Êtes-vous sûr de vouloir supprimer cet étudiant?", 
            "Confirmation de suppression", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirmation == JOptionPane.YES_OPTION) {
            try {
                boolean succes = etudiantDAO.deleteEtudiant(id);
                
                if (succes) {
                    JOptionPane.showMessageDialog(null, "Étudiant supprimé avec succès!", 
                                                "Succès", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Erreur lors de la suppression de l'étudiant!", 
                                                "Erreur", JOptionPane.ERROR_MESSAGE);
                }
                
                return succes;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erreur lors de la suppression: " + e.getMessage(), 
                                            "Erreur", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        }
        
        return false; // Suppression annulée
    }
    
    // 4. Rechercher un étudiant par ID
    public Etudiant rechercherEtudiantParId(int id) {
        try {
            Etudiant etudiant = etudiantDAO.getEtudiantById(id);
            
            if (etudiant == null) {
                JOptionPane.showMessageDialog(null, "Aucun étudiant trouvé avec cet ID!", 
                                            "Recherche", JOptionPane.INFORMATION_MESSAGE);
            }
            
            return etudiant;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la recherche: " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    // 5. Récupérer tous les étudiants
    public List<Etudiant> obtenirTousLesEtudiants() {
        try {
            List<Etudiant> etudiants = etudiantDAO.getAllEtudiants();
            
            if (etudiants.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Aucun étudiant trouvé dans la base de données!", 
                                            "Information", JOptionPane.INFORMATION_MESSAGE);
            }
            
            return etudiants;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la récupération: " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return new java.util.ArrayList<>();
        }
    }
    
    // 6. Obtenir la liste des niveaux existants dans la base de données
    public Set<String> obtenirNiveauxExistants() {
        Set<String> niveaux = new HashSet<>();
        try {
            List<Etudiant> etudiants = etudiantDAO.getAllEtudiants();
            for (Etudiant etudiant : etudiants) {
                if (etudiant.getNiveau() != null && !etudiant.getNiveau().trim().isEmpty()) {
                    niveaux.add(etudiant.getNiveau().trim());
                }
            }
            // Ajouter quelques niveaux par défaut si la base est vide
            if (niveaux.isEmpty()) {
                niveaux.add("Licence");
                niveaux.add("Master");
                niveaux.add("Doctorat");
            }
        } catch (Exception e) {
            // En cas d'erreur, retourner des valeurs par défaut
            niveaux.add("Licence");
            niveaux.add("Master");
            niveaux.add("Doctorat");
        }
        return niveaux;
    }
    
    // 7. Obtenir la liste des filières existantes dans la base de données
    public Set<String> obtenirFilieresExistantes() {
        Set<String> filieres = new HashSet<>();
        try {
            List<Etudiant> etudiants = etudiantDAO.getAllEtudiants();
            for (Etudiant etudiant : etudiants) {
                if (etudiant.getFiliere() != null && !etudiant.getFiliere().trim().isEmpty()) {
                    filieres.add(etudiant.getFiliere().trim());
                }
            }
            // Ajouter quelques filières par défaut si la base est vide
            if (filieres.isEmpty()) {
                filieres.add("Informatique");
                filieres.add("Mathématiques");
                filieres.add("Physique");
                filieres.add("Économie");
                filieres.add("Biologie");
                filieres.add("Chimie");
            }
        } catch (Exception e) {
            // En cas d'erreur, retourner des valeurs par défaut
            filieres.add("Informatique");
            filieres.add("Mathématiques");
            filieres.add("Physique");
            filieres.add("Économie");
            filieres.add("Biologie");
            filieres.add("Chimie");
        }
        return filieres;
    }
    
    // 8. Rechercher des étudiants par critères
    public List<Etudiant> rechercherEtudiants(String critere, String valeur) {
        try {
            List<Etudiant> tousEtudiants = etudiantDAO.getAllEtudiants();
            List<Etudiant> resultats = new java.util.ArrayList<>();
            
            for (Etudiant etudiant : tousEtudiants) {
                boolean correspond = false;
                
                switch (critere.toLowerCase()) {
                    case "nom":
                        correspond = etudiant.getNom().toLowerCase().contains(valeur.toLowerCase());
                        break;
                    case "prenom":
                        correspond = etudiant.getPrenom().toLowerCase().contains(valeur.toLowerCase());
                        break;
                    case "cne":
                        correspond = etudiant.getCne().toLowerCase().contains(valeur.toLowerCase());
                        break;
                    case "email":
                        correspond = etudiant.getEmail().toLowerCase().contains(valeur.toLowerCase());
                        break;
                    case "filiere":
                        correspond = etudiant.getFiliere().toLowerCase().contains(valeur.toLowerCase());
                        break;
                    case "niveau":
                        correspond = etudiant.getNiveau().toLowerCase().contains(valeur.toLowerCase());
                        break;
                }
                
                if (correspond) {
                    resultats.add(etudiant);
                }
            }
            
            if (resultats.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Aucun étudiant trouvé pour ce critère!", 
                                            "Recherche", JOptionPane.INFORMATION_MESSAGE);
            }
            
            return resultats;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la recherche: " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return new java.util.ArrayList<>();
        }
    }
    
    // 9. Méthode de validation des données pour l'ajout
    private boolean validerDonnees(String nom, String prenom, String cne, String email, 
                                 String niveauEtude, String dateNaissance, String filiere) {
        
        // Vérifier que les champs obligatoires ne sont pas vides
        if (nom == null || nom.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (prenom == null || prenom.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le prénom est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (cne == null || cne.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le CNE est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (email == null || email.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "L'email est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Validation de l'email (format basique)
        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(null, "Format d'email invalide!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (niveauEtude == null || niveauEtude.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le niveau d'étude est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (dateNaissance == null || dateNaissance.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "La date de naissance est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (filiere == null || filiere.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "La filière est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            // Vérifier l'unicité du CNE
            if (etudiantDAO.existeCNE(cne)) {
                JOptionPane.showMessageDialog(null, "Ce CNE existe déjà!", 
                                            "Erreur de validation", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Vérifier l'unicité de l'email
            if (etudiantDAO.existeEmail(email)) {
                JOptionPane.showMessageDialog(null, "Cet email existe déjà!", 
                                            "Erreur de validation", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la validation: " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    // 10. Méthode de validation des données pour la modification
    private boolean validerDonneesModification(int id, String nom, String prenom, String cne, String email, 
                                             String niveauEtude, String dateNaissance, String filiere) {
        
        // Vérifications de base (mêmes que pour l'ajout)
        if (nom == null || nom.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (prenom == null || prenom.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le prénom est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (cne == null || cne.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le CNE est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (email == null || email.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "L'email est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Validation de l'email
        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(null, "Format d'email invalide!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (niveauEtude == null || niveauEtude.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le niveau d'étude est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (dateNaissance == null || dateNaissance.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "La date de naissance est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (filiere == null || filiere.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "La filière est obligatoire!", 
                                        "Erreur de validation", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            // Pour la modification, vérifier l'unicité mais exclure l'étudiant actuel
            Etudiant etudiantActuel = etudiantDAO.getEtudiantById(id);
            if (etudiantActuel == null) {
                JOptionPane.showMessageDialog(null, "Étudiant introuvable!", 
                                            "Erreur", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Vérifier CNE uniquement si différent de celui actuel
            if (!cne.equals(etudiantActuel.getCne()) && etudiantDAO.existeCNE(cne)) {
                JOptionPane.showMessageDialog(null, "Ce CNE existe déjà!", 
                                            "Erreur de validation", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Vérifier email uniquement si différent de celui actuel
            if (!email.equals(etudiantActuel.getEmail()) && etudiantDAO.existeEmail(email)) {
                JOptionPane.showMessageDialog(null, "Cet email existe déjà!", 
                                            "Erreur de validation", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la validation: " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    // 11. Méthode utilitaire pour obtenir les statistiques
    public String obtenirStatistiques() {
        try {
            List<Etudiant> etudiants = etudiantDAO.getAllEtudiants();
            
            if (etudiants.isEmpty()) {
                return "Aucun étudiant dans la base de données.";
            }
            
            // Compter par filière
            java.util.Map<String, Integer> compteurFiliere = new java.util.HashMap<>();
            java.util.Map<String, Integer> compteurNiveau = new java.util.HashMap<>();
            
            for (Etudiant etudiant : etudiants) {
                // Compter par filière
                compteurFiliere.put(etudiant.getFiliere(), 
                    compteurFiliere.getOrDefault(etudiant.getFiliere(), 0) + 1);
                
                // Compter par niveau
                compteurNiveau.put(etudiant.getNiveau(), 
                    compteurNiveau.getOrDefault(etudiant.getNiveau(), 0) + 1);
            }
            
            StringBuilder stats = new StringBuilder();
            stats.append("=== STATISTIQUES ===\n");
            stats.append("Nombre total d'étudiants: ").append(etudiants.size()).append("\n\n");
            
            stats.append("Répartition par filière:\n");
            for (java.util.Map.Entry<String, Integer> entry : compteurFiliere.entrySet()) {
                stats.append("- ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
            }
            
            stats.append("\nRépartition par niveau:\n");
            for (java.util.Map.Entry<String, Integer> entry : compteurNiveau.entrySet()) {
                stats.append("- ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
            }
            
            return stats.toString();
        } catch (Exception e) {
            return "Erreur lors de la génération des statistiques: " + e.getMessage();
        }
    }
    
    // 12. Obtenir le nombre total d'étudiants
    public int obtenirNombreTotalEtudiants() {
        try {
            return etudiantDAO.countAllEtudiants();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    // 13. Obtenir un étudiant par username (email ou CNE)
    public Etudiant obtenirEtudiantParUsername(String username) {
        try {
            return etudiantDAO.getEtudiantByUsername(username);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, 
                "Erreur lors de la recherche de l'étudiant: " + e.getMessage(),
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    
    
    // 14. Méthode pour valider le format de date
    public boolean validerFormatDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            return false;
        }
        
        // Vérifier le format YYYY-MM-DD ou DD/MM/YYYY
        String dateRegex1 = "\\d{4}-\\d{2}-\\d{2}";  // YYYY-MM-DD
        String dateRegex2 = "\\d{2}/\\d{2}/\\d{4}";  // DD/MM/YYYY
        
        return date.matches(dateRegex1) || date.matches(dateRegex2);
    }
}