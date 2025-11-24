package controller;

import dao.UtilisateurDAO;
import model.Utilisateur;
import util.PasswordUtil;
import util.ValidationUtil;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Contrôleur pour la gestion des utilisateurs
 * Gère la logique métier et fait le lien entre l'interface utilisateur et la couche DAO
 */
public class UtilisateurController {
    
    private UtilisateurDAO utilisateurDAO;
    private Utilisateur utilisateurConnecte;
    
    // Patterns de validation
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private static final Pattern USERNAME_PATTERN = 
        Pattern.compile("^[a-zA-Z0-9_]{3,20}$");
    
    public UtilisateurController() {
        this.utilisateurDAO = new UtilisateurDAO();
        this.utilisateurConnecte = null;
    }
    
    public UtilisateurController(UtilisateurDAO utilisateurDAO) {
        this.utilisateurDAO = utilisateurDAO;
        this.utilisateurConnecte = null;
    }
    
    
    
    
    
    /**
     * Authentifier un utilisateur
     */
    public ResultatOperation<Utilisateur> authentifier(String username, String password) {
        try {
            // Validation des paramètres
            if (username == null || username.trim().isEmpty()) {
                return ResultatOperation.echec("Le nom d'utilisateur est requis");
            }
            
            if (password == null || password.isEmpty()) {
                return ResultatOperation.echec("Le mot de passe est requis");
            }
            
            // Authentification via DAO
            Optional<Utilisateur> utilisateurOpt = utilisateurDAO.authentifier(username.trim(), password);
            
            if (utilisateurOpt.isPresent()) {
                this.utilisateurConnecte = utilisateurOpt.get();
                return ResultatOperation.succes(this.utilisateurConnecte, "Connexion réussie");
            } else {
                return ResultatOperation.echec("Nom d'utilisateur ou mot de passe incorrect");
            }
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors de l'authentification : " + e.getMessage());
        }
    }
    
    /**
     * Définir manuellement l'utilisateur connecté (pour intégration avec LoginFrame)
     */
    public void setUtilisateurConnecte(Utilisateur utilisateur) {
        this.utilisateurConnecte = utilisateur;
    }
    
    /**
     * Déconnecter l'utilisateur actuel
     */
    public void deconnecter() {
        this.utilisateurConnecte = null;
    }
    
    /**
     * Créer un nouvel utilisateur
     */
    public ResultatOperation<Utilisateur> authentiResultatOperation(String username, String password) {
        try {
            // Validation des paramètres
            if (username == null || username.trim().isEmpty()) {
                return ResultatOperation.echec("Le nom d'utilisateur est requis");
            }
            
            if (password == null || password.isEmpty()) {
                return ResultatOperation.echec("Le mot de passe est requis");
            }
            
            // Authentification via DAO
            Optional<Utilisateur> utilisateurOpt = utilisateurDAO.authentifier(username.trim(), password);
            
            if (utilisateurOpt.isPresent()) {
                this.utilisateurConnecte = utilisateurOpt.get();
                return ResultatOperation.succes(this.utilisateurConnecte, "Connexion réussie");
            } else {
                return ResultatOperation.echec("Nom d'utilisateur ou mot de passe incorrect");
            }
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors de l'authentification : " + e.getMessage());
        }
    }
    
    /**
     * Modifier un utilisateur existant
     */
    public ResultatOperation<Utilisateur> modifierUtilisateur(int id, String username, String email, 
                                                             Utilisateur.Role role, boolean actif, 
                                                             Integer etudiantId) {
        try {
            // Vérifications d'autorisation
            if (!peutModifierUtilisateur(id)) {
                return ResultatOperation.echec("Vous n'avez pas l'autorisation de modifier cet utilisateur");
            }
            
            // Récupérer l'utilisateur existant
            Optional<Utilisateur> utilisateurOpt = utilisateurDAO.obtenirUtilisateurParId(id);
            if (!utilisateurOpt.isPresent()) {
                return ResultatOperation.echec("Utilisateur introuvable");
            }
            
            Utilisateur utilisateur = utilisateurOpt.get();
            
            // Validation des nouvelles données
            ResultatValidation validation = validerDonneesUtilisateur(username, null, email, false);
            if (!validation.isValide()) {
                return ResultatOperation.echec(validation.getMessageErreur());
            }
            
            // Vérifier l'unicité si les données ont changé
            if (!utilisateur.getUsername().equals(username) && utilisateurDAO.usernameExiste(username)) {
                return ResultatOperation.echec("Ce nom d'utilisateur existe déjà");
            }
            
            if (!utilisateur.getEmail().equals(email) && utilisateurDAO.emailExiste(email)) {
                return ResultatOperation.echec("Cette adresse email est déjà utilisée");
            }
            
            // Mettre à jour les données
            utilisateur.setUsername(username.trim());
            utilisateur.setEmail(email.trim().toLowerCase());
            utilisateur.setRole(role);
            utilisateur.setActif(actif);
            utilisateur.setEtudiantId(etudiantId);
            
            if (utilisateurDAO.modifierUtilisateur(utilisateur)) {
                return ResultatOperation.succes(utilisateur, "Utilisateur modifié avec succès");
            } else {
                return ResultatOperation.echec("Erreur lors de la modification de l'utilisateur");
            }
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors de la modification : " + e.getMessage());
        }
    }
    
    /**
     * Supprimer un utilisateur
     */
    public ResultatOperation<Boolean> supprimerUtilisateur(int id) {
        try {
            // Vérifications d'autorisation
            if (!estAdmin()) {
                return ResultatOperation.echec("Seuls les administrateurs peuvent supprimer des utilisateurs");
            }
            
            if (utilisateurConnecte != null && utilisateurConnecte.getId() == id) {
                return ResultatOperation.echec("Vous ne pouvez pas supprimer votre propre compte");
            }
            
            // Vérifier que l'utilisateur existe
            Optional<Utilisateur> utilisateurOpt = utilisateurDAO.obtenirUtilisateurParId(id);
            if (!utilisateurOpt.isPresent()) {
                return ResultatOperation.echec("Utilisateur introuvable");
            }
            
            if (utilisateurDAO.supprimerUtilisateur(id)) {
                return ResultatOperation.succes(true, "Utilisateur supprimé avec succès");
            } else {
                return ResultatOperation.echec("Erreur lors de la suppression de l'utilisateur");
            }
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors de la suppression : " + e.getMessage());
        }
    }
    
    /**
     * Désactiver un utilisateur (alternative plus sûre à la suppression)
     */
    public ResultatOperation<Boolean> desactiverUtilisateur(int id) {
        try {
            if (!estAdmin()) {
                return ResultatOperation.echec("Seuls les administrateurs peuvent désactiver des utilisateurs");
            }
            
            if (utilisateurConnecte != null && utilisateurConnecte.getId() == id) {
                return ResultatOperation.echec("Vous ne pouvez pas désactiver votre propre compte");
            }
            
            if (utilisateurDAO.desactiverUtilisateur(id)) {
                return ResultatOperation.succes(true, "Utilisateur désactivé avec succès");
            } else {
                return ResultatOperation.echec("Erreur lors de la désactivation de l'utilisateur");
            }
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors de la désactivation : " + e.getMessage());
        }
    }
    
    /**
     * Activer un utilisateur
     */
    public ResultatOperation<Boolean> activerUtilisateur(int id) {
        try {
            if (!estAdmin()) {
                return ResultatOperation.echec("Seuls les administrateurs peuvent activer des utilisateurs");
            }
            
            if (utilisateurDAO.activerUtilisateur(id)) {
                return ResultatOperation.succes(true, "Utilisateur activé avec succès");
            } else {
                return ResultatOperation.echec("Erreur lors de l'activation de l'utilisateur");
            }
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors de l'activation : " + e.getMessage());
        }
    }
    
    /**
     * Changer le mot de passe d'un utilisateur
     */
    public ResultatOperation<Boolean> changerMotDePasse(int id, String ancienMotDePasse, String nouveauMotDePasse) {
        try {
            // Vérifier les autorisations
            if (!peutModifierMotDePasse(id)) {
                return ResultatOperation.echec("Vous n'avez pas l'autorisation de changer ce mot de passe");
            }
            
            // Validation du nouveau mot de passe
            if (!ValidationUtil.isMotDePasseValide(nouveauMotDePasse)) {
                return ResultatOperation.echec("Le mot de passe doit contenir au moins 8 caractères, " +
                                             "une majuscule, une minuscule, un chiffre et un caractère spécial");
            }
            
            // Si ce n'est pas un admin qui change le mot de passe, vérifier l'ancien
            if (!estAdmin() || utilisateurConnecte.getId() == id) {
                Optional<Utilisateur> utilisateurOpt = utilisateurDAO.obtenirUtilisateurParId(id);
                if (utilisateurOpt.isPresent()) {
                    if (!PasswordUtil.verifyPassword(ancienMotDePasse, utilisateurOpt.get().getPassword())) {
                        return ResultatOperation.echec("Ancien mot de passe incorrect");
                    }
                }
            }
            
            String motDePasseHash = PasswordUtil.hashPassword(nouveauMotDePasse);
            
            if (utilisateurDAO.changerMotDePasse(id, motDePasseHash)) {
                return ResultatOperation.succes(true, "Mot de passe modifié avec succès");
            } else {
                return ResultatOperation.echec("Erreur lors du changement de mot de passe");
            }
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors du changement de mot de passe : " + e.getMessage());
        }
    }
    
    /**
     * Obtenir un utilisateur par son ID
     */
    public ResultatOperation<Utilisateur> obtenirUtilisateur(int id) {
        try {
            Optional<Utilisateur> utilisateurOpt = utilisateurDAO.obtenirUtilisateurParId(id);
            
            if (utilisateurOpt.isPresent()) {
                return ResultatOperation.succes(utilisateurOpt.get());
            } else {
                return ResultatOperation.echec("Utilisateur introuvable");
            }
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors de la récupération : " + e.getMessage());
        }
    }
    
    /**
     * Lister tous les utilisateurs (réservé aux admins)
     */
    public ResultatOperation<List<Utilisateur>> listerTousLesUtilisateurs() {
        try {
            if (!estAdmin()) {
                return ResultatOperation.echec("Seuls les administrateurs peuvent voir tous les utilisateurs");
            }
            
            List<Utilisateur> utilisateurs = utilisateurDAO.listerTousLesUtilisateurs();
            return ResultatOperation.succes(utilisateurs);
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors de la récupération des utilisateurs : " + e.getMessage());
        }
    }
    
    /**
     * Lister les utilisateurs actifs
     */
    public ResultatOperation<List<Utilisateur>> listerUtilisateursActifs() {
        try {
            if (!estAdmin()) {
                return ResultatOperation.echec("Accès non autorisé");
            }
            
            List<Utilisateur> utilisateurs = utilisateurDAO.listerUtilisateursActifs();
            return ResultatOperation.succes(utilisateurs);
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors de la récupération : " + e.getMessage());
        }
    }
    
    /**
     * Lister les utilisateurs par rôle
     */
    public ResultatOperation<List<Utilisateur>> listerUtilisateursParRole(Utilisateur.Role role) {
        try {
            if (!estAdmin()) {
                return ResultatOperation.echec("Accès non autorisé");
            }
            
            List<Utilisateur> utilisateurs = utilisateurDAO.listerUtilisateursParRole(role);
            return ResultatOperation.succes(utilisateurs);
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors de la récupération : " + e.getMessage());
        }
    }
    
    /**
     * Obtenir des statistiques sur les utilisateurs
     */
    public ResultatOperation<StatistiquesUtilisateurs> obtenirStatistiques() {
        try {
            if (!estAdmin()) {
                return ResultatOperation.echec("Accès non autorisé");
            }
            
            StatistiquesUtilisateurs stats = new StatistiquesUtilisateurs();
            stats.setTotalUtilisateurs(utilisateurDAO.compterUtilisateurs());
            stats.setNombreAdmins(utilisateurDAO.compterUtilisateursParRole(Utilisateur.Role.ADMIN));
            stats.setNombreEtudiants(utilisateurDAO.compterUtilisateursParRole(Utilisateur.Role.ETUDIANT));
            stats.setNombreActifs(utilisateurDAO.listerUtilisateursActifs().size());
            
            return ResultatOperation.succes(stats);
            
        } catch (Exception e) {
            return ResultatOperation.echec("Erreur lors du calcul des statistiques : " + e.getMessage());
        }
    }
    
    // Méthodes utilitaires et de validation
    
    /**
     * Valider les données d'un utilisateur
     */
    private ResultatValidation validerDonneesUtilisateur(String username, String password, String email, boolean nouveauUtilisateur) {
        // Validation username
        if (username == null || username.trim().isEmpty()) {
            return new ResultatValidation(false, "Le nom d'utilisateur est requis");
        }
        
        if (!USERNAME_PATTERN.matcher(username.trim()).matches()) {
            return new ResultatValidation(false, "Le nom d'utilisateur doit contenir entre 3 et 20 caractères alphanumériques ou underscore");
        }
        
        // Validation password (seulement pour nouveaux utilisateurs)
        if (nouveauUtilisateur) {
            if (password == null || password.isEmpty()) {
                return new ResultatValidation(false, "Le mot de passe est requis");
            }
            
            if (!ValidationUtil.isMotDePasseValide(password)) {
                return new ResultatValidation(false, "Le mot de passe doit contenir au moins 8 caractères, une majuscule, une minuscule, un chiffre et un caractère spécial");
            }
        }
        
        // Validation email
        if (email == null || email.trim().isEmpty()) {
            return new ResultatValidation(false, "L'adresse email est requise");
        }
        
        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            return new ResultatValidation(false, "Format d'email invalide");
        }
        
        return new ResultatValidation(true, "Validation réussie");
    }
    
    /**
     * Vérifier si l'utilisateur connecté est admin
     */
    private boolean estAdmin() {
        return utilisateurConnecte != null && utilisateurConnecte.isAdmin();
    }
    
    /**
     * Vérifier si l'utilisateur peut modifier un autre utilisateur
     */
    private boolean peutModifierUtilisateur(int id) {
        if (utilisateurConnecte == null) {
            return false;
        }
        
        // Un admin peut modifier tout le monde
        if (utilisateurConnecte.isAdmin()) {
            return true;
        }
        
        // Un utilisateur peut modifier ses propres données
        return utilisateurConnecte.getId() == id;
    }
    
    /**
     * Vérifier si l'utilisateur peut modifier un mot de passe
     */
    private boolean peutModifierMotDePasse(int id) {
        if (utilisateurConnecte == null) {
            return false;
        }
        
        // Un admin peut changer n'importe quel mot de passe
        if (utilisateurConnecte.isAdmin()) {
            return true;
        }
        
        // Un utilisateur peut changer son propre mot de passe
        return utilisateurConnecte.getId() == id;
    }
    
    // Getters
    public Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }
    
    public boolean estConnecte() {
        return utilisateurConnecte != null;
    }
    
    // Classes internes pour les résultats
    
    /**
     * Classe pour encapsuler les résultats d'opérations
     */
    public static class ResultatOperation<T> {
        private boolean succes;
        private T donnees;
        private String message;
        
        private ResultatOperation(boolean succes, T donnees, String message) {
            this.succes = succes;
            this.donnees = donnees;
            this.message = message;
        }
        
        public static <T> ResultatOperation<T> succes(T donnees) {
            return new ResultatOperation<>(true, donnees, null);
        }
        
        public static <T> ResultatOperation<T> succes(T donnees, String message) {
            return new ResultatOperation<>(true, donnees, message);
        }
        
        public static <T> ResultatOperation<T> echec(String message) {
            return new ResultatOperation<>(false, null, message);
        }
        
        public boolean isSucces() { return succes; }
        public T getDonnees() { return donnees; }
        public String getMessage() { return message; }
    }
    
    /**
     * Classe pour les résultats de validation
     */
    private static class ResultatValidation {
        private boolean valide;
        private String messageErreur;
        
        public ResultatValidation(boolean valide, String messageErreur) {
            this.valide = valide;
            this.messageErreur = messageErreur;
        }
        
        public boolean isValide() { return valide; }
        public String getMessageErreur() { return messageErreur; }
    }
    
    /**
     * Classe pour les statistiques des utilisateurs
     */
    public static class StatistiquesUtilisateurs {
        private int totalUtilisateurs;
        private int nombreAdmins;
        private int nombreEtudiants;
        private int nombreActifs;
        
        // Getters et setters
        public int getTotalUtilisateurs() { return totalUtilisateurs; }
        public void setTotalUtilisateurs(int totalUtilisateurs) { this.totalUtilisateurs = totalUtilisateurs; }
        
        public int getNombreAdmins() { return nombreAdmins; }
        public void setNombreAdmins(int nombreAdmins) { this.nombreAdmins = nombreAdmins; }
        
        public int getNombreEtudiants() { return nombreEtudiants; }
        public void setNombreEtudiants(int nombreEtudiants) { this.nombreEtudiants = nombreEtudiants; }
        
        public int getNombreActifs() { return nombreActifs; }
        public void setNombreActifs(int nombreActifs) { this.nombreActifs = nombreActifs; }
        
        public int getNombreInactifs() { return totalUtilisateurs - nombreActifs; }
        
        @Override
        public String toString() {
            return "StatistiquesUtilisateurs{" +
                    "totalUtilisateurs=" + totalUtilisateurs +
                    ", nombreAdmins=" + nombreAdmins +
                    ", nombreEtudiants=" + nombreEtudiants +
                    ", nombreActifs=" + nombreActifs +
                    ", nombreInactifs=" + getNombreInactifs() +
                    '}';
        }
    }
}