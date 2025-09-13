package com.immo.model;

/**
 * Enumération des statuts possibles d'un contrat de location
 */
public enum StatutContrat {
    /**
     * Contrat actif et en cours
     */
    ACTIF("Actif", "Le contrat est actif et en cours", "success"),

    /**
     * Contrat résilié avant son terme
     */
    RESILIE("Résilié", "Le contrat a été résilié avant son terme", "warning"),

    /**
     * Contrat arrivé à expiration
     */
    EXPIRE("Expiré", "Le contrat est arrivé à expiration", "info");

    private final String libelle;
    private final String description;
    private final String badgeClass;

    StatutContrat(String libelle, String description, String badgeClass) {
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
    public static StatutContrat fromString(String statut) {
        if (statut != null) {
            for (StatutContrat s : StatutContrat.values()) {
                if (statut.equalsIgnoreCase(s.name()) || statut.equalsIgnoreCase(s.getLibelle())) {
                    return s;
                }
            }
        }
        throw new IllegalArgumentException("Statut de contrat invalide: " + statut);
    }

    /**
     * Vérifie si le contrat est actif
     */
    public boolean isActif() {
        return this == ACTIF;
    }

    /**
     * Vérifie si le contrat est résilié
     */
    public boolean isResilie() {
        return this == RESILIE;
    }

    /**
     * Vérifie si le contrat est expiré
     */
    public boolean isExpire() {
        return this == EXPIRE;
    }

    /**
     * Vérifie si le contrat est terminé (résilié ou expiré)
     */
    public boolean isTermine() {
        return this == RESILIE || this == EXPIRE;
    }

    /**
     * Retourne tous les statuts sous forme de tableau de libellés
     */
    public static String[] getLibelles() {
        StatutContrat[] statuts = values();
        String[] libelles = new String[statuts.length];
        for (int i = 0; i < statuts.length; i++) {
            libelles[i] = statuts[i].getLibelle();
        }
        return libelles;
    }

    @Override
    public String toString() {
        return libelle;
    }
}