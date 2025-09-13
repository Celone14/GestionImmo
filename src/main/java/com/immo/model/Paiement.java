package com.immo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "paiements")
public class Paiement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal montant;

    @Column(name = "date_paiement")
    @Temporal(TemporalType.TIMESTAMP)
    private Date datePaiement;

    @Column(name = "mois_reference", nullable = false)
    private String moisReference; // Format: "YYYY-MM"

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutPaiement statut;

    @Column(name = "date_creation")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreation;

    @ManyToOne
    @JoinColumn(name = "contrat_location_id", nullable = false)
    private ContratLocation contratLocation;

    // Constructeurs
    public Paiement() {
        this.dateCreation = new Date();
        this.statut = StatutPaiement.EN_ATTENTE;
    }

    public Paiement(BigDecimal montant, String moisReference, ContratLocation contratLocation) {
        this();
        this.montant = montant;
        this.moisReference = moisReference;
        this.contratLocation = contratLocation;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getMontant() { return montant; }
    public void setMontant(BigDecimal montant) { this.montant = montant; }

    public Date getDatePaiement() { return datePaiement; }
    public void setDatePaiement(Date datePaiement) { this.datePaiement = datePaiement; }

    public String getMoisReference() { return moisReference; }
    public void setMoisReference(String moisReference) { this.moisReference = moisReference; }

    public StatutPaiement getStatut() { return statut; }
    public void setStatut(StatutPaiement statut) { this.statut = statut; }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }

    public ContratLocation getContratLocation() { return contratLocation; }
    public void setContratLocation(ContratLocation contratLocation) {
        this.contratLocation = contratLocation;
    }
}