package controller;

import model.Enseignant;
import dao.EnseignantDAO;

import javax.swing.*;
import java.util.List;
import java.util.regex.Pattern;

public class EnseignantController {
    private EnseignantDAO enseignantDAO;
    
    public EnseignantController() {
        this.enseignantDAO = new EnseignantDAO();
    }
    
    // Ajouter un enseignant avec validation
    public boolean ajouterEnseignant(String nom, String prenom, String email, String departement) {
        try {
            // Validation des données
            String messageErreur = validerDonneesEnseignant(nom, prenom, email, departement);
            if (!messageErreur.isEmpty()) {
                JOptionPane.showMessageDialog(null, messageErreur, "Erreur de validation", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Vérifier si l'email existe déjà
            if (enseignantDAO.emailExiste(email)) {
                JOptionPane.showMessageDialog(null, "Un enseignant avec cet email existe déjà !", 
                                            "Email déjà utilisé", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Créer l'enseignant
            Enseignant enseignant = new Enseignant(0, nom.trim(), prenom.trim(), 
                                                 email.trim().toLowerCase(), departement.trim());
            
            // Ajouter à la base de données
            boolean resultat = enseignantDAO.ajouterEnseignant(enseignant);
            
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Enseignant ajouté avec succès !", 
                                            "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout de l'enseignant.", 
                                            "Erreur", JOptionPane.ERROR_MESSAGE);
            }
            
            return resultat;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur inattendue : " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    // Modifier un enseignant avec validation
    public boolean modifierEnseignant(int id, String nom, String prenom, String email, String departement) {
        try {
            // Validation des données
            String messageErreur = validerDonneesEnseignant(nom, prenom, email, departement);
            if (!messageErreur.isEmpty()) {
                JOptionPane.showMessageDialog(null, messageErreur, "Erreur de validation", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Vérifier si l'enseignant existe
            Enseignant enseignantExistant = enseignantDAO.getEnseignantById(id);
            if (enseignantExistant == null) {
                JOptionPane.showMessageDialog(null, "Enseignant introuvable !", 
                                            "Erreur", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Vérifier si l'email est utilisé par un autre enseignant
            if (enseignantDAO.emailExistePourAutre(email, id)) {
                JOptionPane.showMessageDialog(null, "Cet email est déjà utilisé par un autre enseignant !", 
                                            "Email déjà utilisé", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Créer l'enseignant modifié
            Enseignant enseignant = new Enseignant(id, nom.trim(), prenom.trim(), 
                                                 email.trim().toLowerCase(), departement.trim());
            
            // Modifier dans la base de données
            boolean resultat = enseignantDAO.modifierEnseignant(enseignant);
            
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Enseignant modifié avec succès !", 
                                            "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Erreur lors de la modification de l'enseignant.", 
                                            "Erreur", JOptionPane.ERROR_MESSAGE);
            }
            
            return resultat;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur inattendue : " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    // Supprimer un enseignant avec confirmation
    public boolean supprimerEnseignant(int id) {
        try {
            // Vérifier si l'enseignant existe
            Enseignant enseignant = enseignantDAO.getEnseignantById(id);
            if (enseignant == null) {
                JOptionPane.showMessageDialog(null, "Enseignant introuvable !", 
                                            "Erreur", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Demander confirmation
            int confirmation = JOptionPane.showConfirmDialog(null, 
                "Êtes-vous sûr de vouloir supprimer l'enseignant :\n" + 
                enseignant.getPrenom() + " " + enseignant.getNom() + " (" + enseignant.getEmail() + ") ?\n\n" +
                "Cette action est irréversible !",
                "Confirmation de suppression", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.QUESTION_MESSAGE);
            
            if (confirmation != JOptionPane.YES_OPTION) {
                return false;
            }
            
            // Supprimer de la base de données
            boolean resultat = enseignantDAO.supprimerEnseignant(id);
            
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Enseignant supprimé avec succès !", 
                                            "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Erreur lors de la suppression de l'enseignant.", 
                                            "Erreur", JOptionPane.ERROR_MESSAGE);
            }
            
            return resultat;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur inattendue : " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    // Rechercher un enseignant par ID
    public Enseignant trouverEnseignantParId(int id) {
        try {
            return enseignantDAO.getEnseignantById(id);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la recherche : " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    // Rechercher un enseignant par email
    public Enseignant trouverEnseignantParEmail(String email) {
        try {
            if (email == null || email.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "L'email ne peut pas être vide !", 
                                            "Erreur", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            return enseignantDAO.trouverParEmail(email.trim().toLowerCase());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la recherche : " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    // Lister tous les enseignants
    public List<Enseignant> listerTousLesEnseignants() {
        try {
            return enseignantDAO.listerTousLesEnseignants();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des enseignants : " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    // Rechercher des enseignants par terme
    public List<Enseignant> rechercherEnseignants(String terme) {
        try {
            if (terme == null || terme.trim().isEmpty()) {
                return listerTousLesEnseignants();
            }
            return enseignantDAO.rechercherEnseignants(terme.trim());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la recherche : " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    // Lister les enseignants par département
    public List<Enseignant> listerEnseignantsParDepartement(String departement) {
        try {
            if (departement == null || departement.trim().isEmpty()) {
                return listerTousLesEnseignants();
            }
            return enseignantDAO.listerParDepartement(departement.trim());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la récupération : " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    // Obtenir le nombre total d'enseignants
    public int obtenirNombreEnseignants() {
        try {
            return enseignantDAO.compterEnseignants();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors du comptage : " + e.getMessage(), 
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
            return 0;
        }
    }
    
    // Valider les données d'un enseignant
    private String validerDonneesEnseignant(String nom, String prenom, String email, String departement) {
        StringBuilder erreurs = new StringBuilder();
        
        // Validation du nom
        if (nom == null || nom.trim().isEmpty()) {
            erreurs.append("- Le nom est obligatoire.\n");
        } else if (nom.trim().length() < 2) {
            erreurs.append("- Le nom doit contenir au moins 2 caractères.\n");
        } else if (nom.trim().length() > 50) {
            erreurs.append("- Le nom ne peut pas dépasser 50 caractères.\n");
        }
        
        // Validation du prénom
        if (prenom == null || prenom.trim().isEmpty()) {
            erreurs.append("- Le prénom est obligatoire.\n");
        } else if (prenom.trim().length() < 2) {
            erreurs.append("- Le prénom doit contenir au moins 2 caractères.\n");
        } else if (prenom.trim().length() > 50) {
            erreurs.append("- Le prénom ne peut pas dépasser 50 caractères.\n");
        }
        
        // Validation de l'email
        if (email == null || email.trim().isEmpty()) {
            erreurs.append("- L'email est obligatoire.\n");
        } else {
            String emailPattern = "^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})$";
            if (!Pattern.matches(emailPattern, email.trim())) {
                erreurs.append("- L'email n'est pas valide.\n");
            } else if (email.trim().length() > 100) {
                erreurs.append("- L'email ne peut pas dépasser 100 caractères.\n");
            }
        }
        
        // Validation du département
        if (departement == null || departement.trim().isEmpty()) {
            erreurs.append("- Le département est obligatoire.\n");
        } else if (departement.trim().length() < 2) {
            erreurs.append("- Le département doit contenir au moins 2 caractères.\n");
        } else if (departement.trim().length() > 50) {
            erreurs.append("- Le département ne peut pas dépasser 50 caractères.\n");
        }
        
        return erreurs.toString();
    }
    
    // Méthode utilitaire pour formater l'affichage d'un enseignant
    public String formaterEnseignant(Enseignant enseignant) {
        if (enseignant == null) {
            return "Enseignant non trouvé";
        }
        return String.format("%s %s - %s (%s)", 
                           enseignant.getPrenom(), 
                           enseignant.getNom(), 
                           enseignant.getDepartement(),
                           enseignant.getEmail());
    }
    
    // Vérifier si un email est disponible
    public boolean emailDisponible(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return !enseignantDAO.emailExiste(email.trim().toLowerCase());
    }
    /**
     * Obtenir le nombre total d'enseignants
     * @return le nombre total d'enseignants dans la base de données
     */
    public int obtenirNombreTotalEnseignants() {
        try {
            return enseignantDAO.countAllEnseignants();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}