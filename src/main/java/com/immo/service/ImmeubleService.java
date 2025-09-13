package com.immo.service;

import com.immo.dao.ImmeubleDAO;
import com.immo.dao.UniteLocationDAO;
import com.immo.model.Immeuble;
import com.immo.model.Proprietaire;
import com.immo.model.UniteLocation;
import java.util.List;

public class ImmeubleService {
    private final ImmeubleDAO immeubleDAO;
    private final UniteLocationDAO uniteLocationDAO;

    public ImmeubleService() {
        this.immeubleDAO = new ImmeubleDAO();
        this.uniteLocationDAO = new UniteLocationDAO();
    }

    /**
     * Trouver un immeuble par son ID
     */
    public Immeuble trouverImmeubleParId(Long id) {
        return immeubleDAO.findById(id).orElse(null);
    }

    /**
     * Trouver tous les immeubles
     */
    public List<Immeuble> trouverTousLesImmeubles() {
        return immeubleDAO.findAll();
    }

    /**
     * Trouver les immeubles d'un propriétaire
     */
    public List<Immeuble> trouverImmeublesParProprietaire(Proprietaire proprietaire) {
        return immeubleDAO.findByProprietaire(proprietaire);
    }

    /**
     * Trouver les immeubles par ville
     */
    public List<Immeuble> trouverImmeublesParVille(String ville) {
        return immeubleDAO.findByVille(ville);
    }

    /**
     * Trouver les immeubles par nom
     */
    public List<Immeuble> trouverImmeublesParNom(String nom) {
        return immeubleDAO.findByNom(nom);
    }

    /**
     * Trouver les immeubles avec des unités disponibles
     */
    public List<Immeuble> trouverImmeublesAvecUnitesDisponibles() {
        return immeubleDAO.findWithUnitesDisponibles();
    }

    /**
     * Créer un nouvel immeuble
     */
    public Immeuble creerImmeuble(Immeuble immeuble) {
        // Validation des données
        if (immeuble.getNom() == null || immeuble.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de l'immeuble est obligatoire");
        }
        if (immeuble.getAdresse() == null || immeuble.getAdresse().trim().isEmpty()) {
            throw new IllegalArgumentException("L'adresse de l'immeuble est obligatoire");
        }
        if (immeuble.getProprietaire() == null) {
            throw new IllegalArgumentException("Le propriétaire de l'immeuble est obligatoire");
        }

        return immeubleDAO.save(immeuble);
    }

    /**
     * Modifier un immeuble existant
     */
    public Immeuble modifierImmeuble(Immeuble immeuble) {
        // Vérifier que l'immeuble existe
        Immeuble existingImmeuble = immeubleDAO.findById(immeuble.getId()).orElse(null);
        if (existingImmeuble == null) {
            throw new IllegalArgumentException("Immeuble non trouvé avec l'ID: " + immeuble.getId());
        }

        // Validation des données
        if (immeuble.getNom() == null || immeuble.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de l'immeuble est obligatoire");
        }
        if (immeuble.getAdresse() == null || immeuble.getAdresse().trim().isEmpty()) {
            throw new IllegalArgumentException("L'adresse de l'immeuble est obligatoire");
        }

        return immeubleDAO.update(immeuble);
    }

    /**
     * Supprimer un immeuble
     */
    public void supprimerImmeuble(Long id) {
        // Vérifier que l'immeuble existe
        Immeuble immeuble = immeubleDAO.findById(id).orElse(null);
        if (immeuble == null) {
            throw new IllegalArgumentException("Immeuble non trouvé avec l'ID: " + id);
        }

        // Vérifier qu'il n'y a pas d'unités de location associées
        List<UniteLocation> unites = uniteLocationDAO.findByImmeuble(immeuble);
        if (unites != null && !unites.isEmpty()) {
            throw new IllegalStateException("Impossible de supprimer l'immeuble car il contient des unités de location");
        }

        immeubleDAO.deleteById(id);
    }

    /**
     * Compter le nombre d'immeubles d'un propriétaire
     */
    public long compterImmeublesParProprietaire(Proprietaire proprietaire) {
        return immeubleDAO.countByProprietaire(proprietaire);
    }

    /**
     * Vérifier si un propriétaire peut accéder à un immeuble
     */
    public boolean verifierProprieteImmeuble(Long immeubleId, Proprietaire proprietaire) {
        if (immeubleId == null || proprietaire == null) {
            return false;
        }

        Immeuble immeuble = immeubleDAO.findById(immeubleId).orElse(null);
        return immeuble != null && immeuble.getProprietaire().getId().equals(proprietaire.getId());
    }

    /**
     * Calculer le revenu mensuel total d'un propriétaire
     */
    public double calculerRevenuMensuel(Proprietaire proprietaire) {
        List<Immeuble> immeubles = immeubleDAO.findByProprietaire(proprietaire);
        double revenuTotal = 0.0;

        for (Immeuble immeuble : immeubles) {
            List<UniteLocation> unites = uniteLocationDAO.findByImmeuble(immeuble);
            for (UniteLocation unite : unites) {
                if (!unite.getEstDisponible() && unite.getContratLocation() != null) {
                    revenuTotal += unite.getLoyerMensuel().doubleValue();
                }
            }
        }

        return revenuTotal;
    }

    /**
     * Calculer le taux d'occupation des immeubles d'un propriétaire
     */
    public double calculerTauxOccupation(Proprietaire proprietaire) {
        List<Immeuble> immeubles = immeubleDAO.findByProprietaire(proprietaire);
        int totalUnites = 0;
        int unitesOccupees = 0;

        for (Immeuble immeuble : immeubles) {
            List<UniteLocation> unites = uniteLocationDAO.findByImmeuble(immeuble);
            totalUnites += unites.size();
            for (UniteLocation unite : unites) {
                if (!unite.getEstDisponible()) {
                    unitesOccupees++;
                }
            }
        }

        if (totalUnites == 0) {
            return 0.0;
        }

        return (double) unitesOccupees / totalUnites * 100;
    }
}