package com.immo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
public class Proprietaire extends Utilisateur {

    @OneToMany(mappedBy = "proprietaire")
    private List<Immeuble> immeubles;

    // Constructeurs
    public Proprietaire() {
        super();
        this.setRole(RoleUtilisateur.PROPRIETAIRE);
    }

    public Proprietaire(String email, String motDePasse, String nomComplet) {
        super(email, motDePasse, nomComplet, RoleUtilisateur.PROPRIETAIRE);
    }

    // Getters et Setters
    public List<Immeuble> getImmeubles() { return immeubles; }
    public void setImmeubles(List<Immeuble> immeubles) { this.immeubles = immeubles; }
}