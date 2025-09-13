package com.immo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
public class Locataire extends Utilisateur {

    @OneToMany(mappedBy = "locataire")
    private List<ContratLocation> contratsLocation;

    // Constructeurs
    public Locataire() {
        super();
        this.setRole(RoleUtilisateur.LOCATAIRE);
    }

    public Locataire(String email, String motDePasse, String nomComplet) {
        super(email, motDePasse, nomComplet, RoleUtilisateur.LOCATAIRE);
    }

    // Getters et Setters
    public List<ContratLocation> getContratsLocation() { return contratsLocation; }
    public void setContratsLocation(List<ContratLocation> contratsLocation) {
        this.contratsLocation = contratsLocation;
    }
}