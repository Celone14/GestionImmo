package com.immo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "immeubles")
public class Immeuble {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String adresse;

    @Column(length = 1000)
    private String description;

    @ElementCollection
    @CollectionTable(name = "immeuble_equipements", joinColumns = @JoinColumn(name = "immeuble_id"))
    @Column(name = "equipement")
    private List<String> equipements;

    @Column(name = "nombre_unites")
    private Integer nombreUnites;

    @ManyToOne
    @JoinColumn(name = "proprietaire_id", nullable = false)
    private Proprietaire proprietaire;

    @OneToMany(mappedBy = "immeuble", cascade = CascadeType.ALL)
    private List<UniteLocation> unitesLocation;

    // Constructeurs
    public Immeuble() {}

    public Immeuble(String nom, String adresse, Proprietaire proprietaire) {
        this.nom = nom;
        this.adresse = adresse;
        this.proprietaire = proprietaire;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getEquipements() { return equipements; }
    public void setEquipements(List<String> equipements) { this.equipements = equipements; }

    public Integer getNombreUnites() { return nombreUnites; }
    public void setNombreUnites(Integer nombreUnites) { this.nombreUnites = nombreUnites; }

    public Proprietaire getProprietaire() { return proprietaire; }
    public void setProprietaire(Proprietaire proprietaire) { this.proprietaire = proprietaire; }

    public List<UniteLocation> getUnitesLocation() { return unitesLocation; }
    public void setUnitesLocation(List<UniteLocation> unitesLocation) {
        this.unitesLocation = unitesLocation;
    }
}