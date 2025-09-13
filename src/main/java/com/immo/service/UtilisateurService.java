package com.immo.service;

import com.immo.dao.UtilisateurDAO;
import com.immo.model.Utilisateur;
import com.immo.model.RoleUtilisateur;
import java.util.List;
import java.util.Optional;

public class UtilisateurService {
    private final UtilisateurDAO utilisateurDAO;

    public UtilisateurService() {
        this.utilisateurDAO = new UtilisateurDAO();
    }

    /**
     * Trouver un utilisateur par son ID
     */
    public Optional<Utilisateur> trouverUtilisateurParId(Long id) {
        return utilisateurDAO.findById(id);
    }

    /**
     * Trouver un utilisateur par son email
     */
    public Optional<Utilisateur> trouverUtilisateurParEmail(String email) {
        return utilisateurDAO.findByEmail(email);
    }

    /**
     * Trouver les utilisateurs par rôle
     */
    public List<Utilisateur> trouverUtilisateursParRole(RoleUtilisateur role) {
        return utilisateurDAO.findByRole(role);
    }

    /**
     * Trouver les utilisateurs par nom
     */
    public List<Utilisateur> trouverUtilisateursParNom(String nom) {
        return utilisateurDAO.findByNom(nom);
    }

    /**
     * Créer un nouvel utilisateur
     */
    public Utilisateur creerUtilisateur(Utilisateur utilisateur) {
        // Validation des données
        if (utilisateur.getEmail() == null || utilisateur.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("L'email est obligatoire");
        }
        if (utilisateur.getMotDePasse() == null || utilisateur.getMotDePasse().trim().isEmpty()) {
            throw new IllegalArgumentException("Le mot de passe est obligatoire");
        }
        if (utilisateur.getNomComplet() == null || utilisateur.getNomComplet().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom complet est obligatoire");
        }
        if (utilisateur.getRole() == null) {
            throw new IllegalArgumentException("Le rôle est obligatoire");
        }

        // Vérifier que l'email n'existe pas déjà
        if (utilisateurDAO.emailExists(utilisateur.getEmail())) {
            throw new IllegalArgumentException("Un utilisateur avec cet email existe déjà");
        }

        return utilisateurDAO.save(utilisateur);
    }

    /**
     * Modifier un utilisateur existant
     */
    public Utilisateur modifierUtilisateur(Utilisateur utilisateur) {
        // Vérifier que l'utilisateur existe
        Utilisateur existingUser = utilisateurDAO.findById(utilisateur.getId()).orElse(null);
        if (existingUser == null) {
            throw new IllegalArgumentException("Utilisateur non trouvé avec l'ID: " + utilisateur.getId());
        }

        // Validation des données
        if (utilisateur.getEmail() == null || utilisateur.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("L'email est obligatoire");
        }
        if (utilisateur.getNomComplet() == null || utilisateur.getNomComplet().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom complet est obligatoire");
        }
        if (utilisateur.getRole() == null) {
            throw new IllegalArgumentException("Le rôle est obligatoire");
        }

        // Vérifier que l'email n'existe pas pour un autre utilisateur
        if (utilisateurDAO.emailExistsForOtherUser(utilisateur.getEmail(), utilisateur.getId())) {
            throw new IllegalArgumentException("Un autre utilisateur avec cet email existe déjà");
        }

        return utilisateurDAO.update(utilisateur);
    }

    /**
     * Supprimer un utilisateur
     */
    public void supprimerUtilisateur(Long id) {
        // Vérifier que l'utilisateur existe
        Utilisateur utilisateur = utilisateurDAO.findById(id).orElse(null);
        if (utilisateur == null) {
            throw new IllegalArgumentException("Utilisateur non trouvé avec l'ID: " + id);
        }

        // Empêcher la suppression de l'administrateur principal
        if (utilisateur.getRole() == RoleUtilisateur.ADMIN) {
            long adminCount = utilisateurDAO.countByRole(RoleUtilisateur.ADMIN);
            if (adminCount <= 1) {
                throw new IllegalStateException("Impossible de supprimer le dernier administrateur");
            }
        }

        utilisateurDAO.deleteById(id);
    }

    /**
     * Authentifier un utilisateur
     */
    public boolean authentifier(String email, String motDePasse) {
        if (email == null || email.trim().isEmpty() || motDePasse == null || motDePasse.trim().isEmpty()) {
            return false;
        }

        Optional<Utilisateur> utilisateurOpt = utilisateurDAO.findByEmail(email);
        return utilisateurOpt.isPresent() &&
                utilisateurOpt.get().getMotDePasse().equals(motDePasse);
    }

    /**
     * Changer le mot de passe d'un utilisateur
     */
    public boolean changerMotDePasse(Long userId, String ancienMotDePasse, String nouveauMotDePasse) {
        if (nouveauMotDePasse == null || nouveauMotDePasse.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nouveau mot de passe est obligatoire");
        }
        if (nouveauMotDePasse.length() < 6) {
            throw new IllegalArgumentException("Le mot de passe doit contenir au moins 6 caractères");
        }

        Optional<Utilisateur> utilisateurOpt = utilisateurDAO.findById(userId);
        if (utilisateurOpt.isEmpty()) {
            throw new IllegalArgumentException("Utilisateur non trouvé");
        }

        Utilisateur utilisateur = utilisateurOpt.get();

        // Vérifier l'ancien mot de passe
        if (!utilisateur.getMotDePasse().equals(ancienMotDePasse)) {
            throw new IllegalArgumentException("L'ancien mot de passe est incorrect");
        }

        // Mettre à jour le mot de passe
        int result = utilisateurDAO.updatePassword(userId, nouveauMotDePasse);
        return result > 0;
    }

    /**
     * Réinitialiser le mot de passe d'un utilisateur (pour admin)
     */
    public boolean reinitialiserMotDePasse(Long userId, String nouveauMotDePasse) {
        if (nouveauMotDePasse == null || nouveauMotDePasse.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nouveau mot de passe est obligatoire");
        }
        if (nouveauMotDePasse.length() < 6) {
            throw new IllegalArgumentException("Le mot de passe doit contenir au moins 6 caractères");
        }

        Optional<Utilisateur> utilisateurOpt = utilisateurDAO.findById(userId);
        if (utilisateurOpt.isEmpty()) {
            throw new IllegalArgumentException("Utilisateur non trouvé");
        }

        int result = utilisateurDAO.updatePassword(userId, nouveauMotDePasse);
        return result > 0;
    }

    /**
     * Vérifier si un email existe
     */
    public boolean verifierEmailExiste(String email) {
        return utilisateurDAO.emailExists(email);
    }

    /**
     * Compter le nombre d'utilisateurs par rôle
     */
    public long compterUtilisateursParRole(RoleUtilisateur role) {
        return utilisateurDAO.countByRole(role);
    }

    /**
     * Trouver les utilisateurs récemment créés
     */
    public List<Utilisateur> trouverUtilisateursRecents(int limit) {
        return utilisateurDAO.findRecentlyCreated(limit);
    }

    /**
     * Vérifier les permissions d'accès
     */
    public boolean peutAccederAvecRole(Long userId, RoleUtilisateur roleRequire) {
        Optional<Utilisateur> utilisateurOpt = utilisateurDAO.findById(userId);
        if (utilisateurOpt.isEmpty()) {
            return false;
        }

        Utilisateur utilisateur = utilisateurOpt.get();

        // Les administrateurs ont accès à tout
        if (utilisateur.getRole() == RoleUtilisateur.ADMIN) {
            return true;
        }

        // Vérifier le rôle spécifique
        return utilisateur.getRole() == roleRequire;
    }

    /**
     * Vérifier si un utilisateur peut modifier un autre utilisateur
     */
    public boolean peutModifierUtilisateur(Long currentUserId, Long targetUserId) {
        // Un utilisateur ne peut se modifier que lui-même, sauf les admins
        Optional<Utilisateur> currentUserOpt = utilisateurDAO.findById(currentUserId);
        Optional<Utilisateur> targetUserOpt = utilisateurDAO.findById(targetUserId);

        if (currentUserOpt.isEmpty() || targetUserOpt.isEmpty()) {
            return false;
        }

        Utilisateur currentUser = currentUserOpt.get();
        Utilisateur targetUser = targetUserOpt.get();

        // Les admins peuvent modifier tout le monde
        if (currentUser.getRole() == RoleUtilisateur.ADMIN) {
            return true;
        }

        // Un utilisateur ne peut modifier que son propre compte
        return currentUser.getId().equals(targetUser.getId());
    }
}