package com.immo.model;

/**
 * Enumération des statuts possibles d'un paiement
 */
public enum StatutPaiement {
    /**
     * Paiement en attente de traitement
     */
    EN_ATTENTE("En attente", "Paiement en attente de traitement", "secondary"),

    /**
     * Paiement effectué avec succès
     */
    PAYE("Payé", "Paiement effectué avec succès", "success"),

    /**
     * Paiement en retard
     */
    EN_RETARD("En retard", "Paiement en retard", "danger"),

    /**
     * Paiement annulé
     */
    ANNULE("Annulé", "Paiement annulé", "warning");

    private final String libelle;
    private final String description;
    private final String badgeClass;

    StatutPaiement(String libelle, String description, String badgeClass) {
        this.libelle = libelle;
        this.description = description;
        this.badgeClass = badgeClass;
    }

    public String getLibelle() {
        return libelle;
    }

    public String getDescription() {
        return description;
    }

    public String getBadgeClass() {
        return badgeClass;
    }

    /**
     * Retourne le statut à partir de son nom
     */
    public static StatutPaiement fromString(String statut) {
        if (statut != null) {
            for (StatutPaiement s : StatutPaiement.values()) {
                if (statut.equalsIgnoreCase(s.name()) || statut.equalsIgnoreCase(s.getLibelle())) {
                    return s;
                }
            }
        }
        throw new IllegalArgumentException("Statut de paiement invalide: " + statut);
    }

    /**
     * Vérifie si le paiement est en attente
     */
    public boolean isEnAttente() {
        return this == EN_ATTENTE;
    }

    /**
     * Vérifie si le paiement est payé
     */
    public boolean isPaye() {
        return this == PAYE;
    }

    /**
     * Vérifie si le paiement est en retard
     */
    public boolean isEnRetard() {
        return this == EN_RETARD;
    }

    /**
     * Vérifie si le paiement est annulé
     */
    public boolean isAnnule() {
        return this == ANNULE;
    }

    /**
     * Vérifie si le paiement est complet (payé)
     */
    public boolean isComplet() {
        return this == PAYE;
    }

    /**
     * Vérifie si le paiement est en cours (en attente ou en retard)
     */
    public boolean isEnCours() {
        return this == EN_ATTENTE || this == EN_RETARD;
    }

    /**
     * Retourne tous les statuts sous forme de tableau de libellés
     */
    public static String[] getLibelles() {
        StatutPaiement[] statuts = values();
        String[] libelles = new String[statuts.length];
        for (int i = 0; i < statuts.length; i++) {
            libelles[i] = statuts[i].getLibelle();
        }
        return libelles;
    }

    /**
     * Détermine le statut approprié en fonction de la date de paiement
     */
    public static StatutPaiement determinerStatut(java.util.Date datePaiement, java.util.Date dateEcheance) {
        if (datePaiement != null) {
            return PAYE;
        }

        java.util.Date maintenant = new java.util.Date();
        if (maintenant.after(dateEcheance)) {
            return EN_RETARD;
        }

        return EN_ATTENTE;
    }

    @Override
    public String toString() {
        return libelle;
    }
}