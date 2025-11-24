package controller;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import dao.InscriptionDAO;
import dao.EtudiantDAO;
import dao.CoursDAO;
import model.Inscription;
import model.Etudiant;
import model.Cours;

public class InscriptionController {
    
    private InscriptionDAO inscriptionDAO;
    private EtudiantDAO etudiantDAO;
    private CoursDAO coursDAO;
    
    public InscriptionController() {
        this.inscriptionDAO = new InscriptionDAO();
        this.etudiantDAO = new EtudiantDAO();
        this.coursDAO = new CoursDAO();
    }
    
 // Obtenir toutes les inscriptions
    public List<Inscription> obtenirToutesLesInscriptions() {
        try {
            return inscriptionDAO.obtenirToutesLesInscriptions();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des inscriptions: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return new ArrayList<>(); // Retourner une liste vide en cas d'erreur
        }
    }
    
    // Ajouter une nouvelle inscription
    public boolean ajouterInscription(int idEtudiant, int idCours, String dateInscription, String statut) {
        try {
            // Vérifier si l'étudiant existe
            Etudiant etudiant = etudiantDAO.getEtudiantById(idEtudiant);
            if (etudiant == null) {
                JOptionPane.showMessageDialog(null, "Étudiant non trouvé avec l'ID: " + idEtudiant, 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Vérifier si le cours existe
            Cours cours = coursDAO.getCoursById(idCours);
            if (cours == null) {
                JOptionPane.showMessageDialog(null, "Cours non trouvé avec l'ID: " + idCours, 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Vérifier si l'étudiant n'est pas déjà inscrit à ce cours
            if (inscriptionDAO.estInscrit(idEtudiant, idCours)) {
                JOptionPane.showMessageDialog(null, "L'étudiant est déjà inscrit à ce cours", 
                    "Erreur", JOptionPane.WARNING_MESSAGE);
                return false;
            }
            
            // Vérifier la capacité maximale du cours
            int inscriptionsValidees = inscriptionDAO.compterInscriptionsValidees(idCours);
            if (inscriptionsValidees >= cours.getCapaciteMaximale()) {
                JOptionPane.showMessageDialog(null, "Capacité maximale du cours atteinte", 
                    "Erreur", JOptionPane.WARNING_MESSAGE);
                return false;
            }
            
            // Créer l'inscription
            Inscription inscription = new Inscription(0, idEtudiant, idCours, dateInscription, statut);
            boolean resultat = inscriptionDAO.ajouterInscription(inscription);
            
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Inscription ajoutée avec succès", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout de l'inscription", 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
            
            return resultat;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    // Modifier une inscription
    public boolean modifierInscription(int id, int idEtudiant, int idCours, String dateInscription, String statut) {
        try {
            // Vérifier si l'inscription existe
            Inscription inscriptionExistante = inscriptionDAO.obtenirInscriptionParId(id);
            if (inscriptionExistante == null) {
                JOptionPane.showMessageDialog(null, "Inscription non trouvée", 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            
            // Créer l'inscription modifiée
            Inscription inscription = new Inscription(id, idEtudiant, idCours, dateInscription, statut);
            boolean resultat = inscriptionDAO.modifierInscription(inscription);
            
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Inscription modifiée avec succès", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Erreur lors de la modification de l'inscription", 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
            
            return resultat;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    // Supprimer une inscription
    public boolean supprimerInscription(int id) {
        try {
            int confirmation = JOptionPane.showConfirmDialog(null, 
                "Êtes-vous sûr de vouloir supprimer cette inscription?", 
                "Confirmation", JOptionPane.YES_NO_OPTION);
            
            if (confirmation == JOptionPane.YES_OPTION) {
                boolean resultat = inscriptionDAO.supprimerInscription(id);
                
                if (resultat) {
                    JOptionPane.showMessageDialog(null, "Inscription supprimée avec succès", 
                        "Succès", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Erreur lors de la suppression de l'inscription", 
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                }
                
                return resultat;
            }
            
            return false;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    // Valider une inscription
    public boolean validerInscription(int id) {
        try {
            boolean resultat = inscriptionDAO.validerInscription(id);
            
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Inscription validée avec succès", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Erreur lors de la validation de l'inscription", 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
            
            return resultat;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    // Annuler une inscription
    public boolean annulerInscription(int id) {
        try {
            int confirmation = JOptionPane.showConfirmDialog(null, 
                "Êtes-vous sûr de vouloir annuler cette inscription?", 
                "Confirmation", JOptionPane.YES_NO_OPTION);
            
            if (confirmation == JOptionPane.YES_OPTION) {
                boolean resultat = inscriptionDAO.annulerInscription(id);
                
                if (resultat) {
                    JOptionPane.showMessageDialog(null, "Inscription annulée avec succès", 
                        "Succès", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Erreur lors de l'annulation de l'inscription", 
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                }
                
                return resultat;
            }
            
            return false;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    // Remplir le tableau avec toutes les inscriptions
    public void remplirTableauInscriptions(DefaultTableModel model) {
        try {
            model.setRowCount(0); // Vider le tableau
            List<Inscription> inscriptions = inscriptionDAO.obtenirToutesLesInscriptions();
            
            for (Inscription inscription : inscriptions) {
                // Récupérer les informations de l'étudiant et du cours
                Etudiant etudiant = etudiantDAO.getEtudiantById(inscription.getIdEtudiant());
                Cours cours = coursDAO.getCoursById(inscription.getIdCours());
                
                String nomEtudiant = (etudiant != null) ? etudiant.getNom() + " " + etudiant.getPrenom() : "Inconnu";
                String titreCours = (cours != null) ? cours.getTitre() : "Inconnu";
                
                Object[] ligne = {
                    inscription.getId(),
                    nomEtudiant,
                    titreCours,
                    inscription.getDateInscription(),
                    inscription.getStatut()
                };
                model.addRow(ligne);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors du chargement des inscriptions: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Remplir le tableau avec les inscriptions d'un étudiant
    public void remplirTableauInscriptionsEtudiant(DefaultTableModel model, int idEtudiant) {
        try {
            model.setRowCount(0);
            List<Inscription> inscriptions = inscriptionDAO.obtenirInscriptionsParEtudiant(idEtudiant);
            
            for (Inscription inscription : inscriptions) {
                Cours cours = coursDAO.getCoursById(inscription.getIdCours());
                String titreCours = (cours != null) ? cours.getTitre() : "Inconnu";
                
                Object[] ligne = {
                    inscription.getId(),
                    titreCours,
                    inscription.getDateInscription(),
                    inscription.getStatut()
                };
                model.addRow(ligne);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors du chargement des inscriptions de l'étudiant: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Remplir le tableau avec les inscriptions d'un cours
    public void remplirTableauInscriptionsCours(DefaultTableModel model, int idCours) {
        try {
            model.setRowCount(0);
            List<Inscription> inscriptions = inscriptionDAO.obtenirInscriptionsParCours(idCours);
            
            for (Inscription inscription : inscriptions) {
                Etudiant etudiant = etudiantDAO.getEtudiantById(inscription.getIdEtudiant());
                String nomEtudiant = (etudiant != null) ? etudiant.getNom() + " " + etudiant.getPrenom() : "Inconnu";
                
                Object[] ligne = {
                    inscription.getId(),
                    nomEtudiant,
                    inscription.getDateInscription(),
                    inscription.getStatut()
                };
                model.addRow(ligne);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors du chargement des inscriptions du cours: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Filtrer les inscriptions par statut
    public void filtrerInscriptionsParStatut(DefaultTableModel model, String statut) {
        try {
            model.setRowCount(0);
            List<Inscription> inscriptions = inscriptionDAO.obtenirInscriptionsParStatut(statut);
            
            for (Inscription inscription : inscriptions) {
                Etudiant etudiant = etudiantDAO.getEtudiantById(inscription.getIdEtudiant());
                Cours cours = coursDAO.getCoursById(inscription.getIdCours());
                
                String nomEtudiant = (etudiant != null) ? etudiant.getNom() + " " + etudiant.getPrenom() : "Inconnu";
                String titreCours = (cours != null) ? cours.getTitre() : "Inconnu";
                
                Object[] ligne = {
                    inscription.getId(),
                    nomEtudiant,
                    titreCours,
                    inscription.getDateInscription(),
                    inscription.getStatut()
                };
                model.addRow(ligne);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors du filtrage des inscriptions: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Obtenir l'historique complet d'un étudiant
    public void afficherHistoriqueEtudiant(DefaultTableModel model, int idEtudiant) {
        try {
            model.setRowCount(0);
            List<Inscription> inscriptions = inscriptionDAO.obtenirHistoriqueEtudiant(idEtudiant);
            
            for (Inscription inscription : inscriptions) {
                Cours cours = coursDAO.getCoursById(inscription.getIdCours());
                String titreCours = (cours != null) ? cours.getTitre() : "Inconnu";
                
                Object[] ligne = {
                    inscription.getId(),
                    titreCours,
                    inscription.getDateInscription(),
                    inscription.getStatut()
                };
                model.addRow(ligne);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors du chargement de l'historique: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Vérifier si un étudiant peut s'inscrire à un cours
    public boolean peutSInscrire(int idEtudiant, int idCours) {
        try {
            // Vérifier si déjà inscrit
            if (inscriptionDAO.estInscrit(idEtudiant, idCours)) {
                return false;
            }
            
            // Vérifier la capacité du cours
            Cours cours = coursDAO.getCoursById(idCours);
            if (cours == null) {
                return false;
            }
            
            int inscriptionsValidees = inscriptionDAO.compterInscriptionsValidees(idCours);
            return inscriptionsValidees < cours.getCapaciteMaximale();
            
        } catch (Exception e) {
            return false;
        }
    }
    
    // Obtenir les statistiques d'inscription
    public String obtenirStatistiquesInscription(int idCours) {
        try {
            Cours cours = coursDAO.getCoursById(idCours);
            if (cours == null) {
                return "Cours non trouvé";
            }
            
            int inscriptionsValidees = inscriptionDAO.compterInscriptionsValidees(idCours);
            int capaciteMaximale = cours.getCapaciteMaximale();
            double tauxRemplissage = (double) inscriptionsValidees / capaciteMaximale * 100;
            
            return String.format("Cours: %s\nInscriptions validées: %d/%d\nTaux de remplissage: %.1f%%", 
                cours.getTitre(), inscriptionsValidees, capaciteMaximale, tauxRemplissage);
            
        } catch (Exception e) {
            return "Erreur lors du calcul des statistiques";
        }
    }
    
    // Obtenir une inscription par ID
    public Inscription obtenirInscriptionParId(int id) {
        try {
            return inscriptionDAO.obtenirInscriptionParId(id);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la récupération de l'inscription: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    /**
     * Obtenir le nombre total d'inscriptions
     * @return le nombre total d'inscriptions dans la base de données
     */
    public int obtenirNombreTotalInscriptions() {
        try {
            return inscriptionDAO.countAllInscriptions();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}