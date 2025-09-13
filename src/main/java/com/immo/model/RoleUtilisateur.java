package com.immo.model;

/**
 * Enumération des rôles des utilisateurs dans le système
 */
public enum RoleUtilisateur {
    /**
     * Administrateur du système - Accès complet à toutes les fonctionnalités
     */
    ADMIN("Administrateur", "Accès complet au système"),

    /**
     * Propriétaire d'immeubles - Peut gérer ses immeubles et unités
     */
    PROPRIETAIRE("Propriétaire", "Gestion des immeubles et unités de location"),

    /**
     * Locataire - Peut consulter les offres et gérer ses locations
     */
    LOCATAIRE("Locataire", "Consultation des offres et gestion des locations");

    private final String libelle;
    private final String description;

    RoleUtilisateur(String libelle, String description) {
        this.libelle = libelle;
        this.description = description;
    }

    public String getLibelle() {
        return libelle;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Retourne le rôle à partir de son nom
     */
    public static RoleUtilisateur fromString(String role) {
        if (role != null) {
            for (RoleUtilisateur r : RoleUtilisateur.values()) {
                if (role.equalsIgnoreCase(r.name()) || role.equalsIgnoreCase(r.getLibelle())) {
                    return r;
                }
            }
        }
        throw new IllegalArgumentException("Rôle invalide: " + role);
    }

    /**
     * Vérifie si l'utilisateur a le rôle administrateur
     */
    public boolean isAdmin() {
        return this == ADMIN;
    }

    /**
     * Vérifie si l'utilisateur a le rôle propriétaire
     */
    public boolean isProprietaire() {
        return this == PROPRIETAIRE;
    }

    /**
     * Vérifie si l'utilisateur a le rôle locataire
     */
    public boolean isLocataire() {
        return this == LOCATAIRE;
    }

    /**
     * Retourne tous les rôles sous forme de tableau de libellés
     */
    public static String[] getLibelles() {
        RoleUtilisateur[] roles = values();
        String[] libelles = new String[roles.length];
        for (int i = 0; i < roles.length; i++) {
            libelles[i] = roles[i].getLibelle();
        }
        return libelles;
    }

    @Override
    public String toString() {
        return libelle;
    }
}