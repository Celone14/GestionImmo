package com.immo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "contrats")
public class ContratLocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_debut", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date dateDebut;

    @Column(name = "date_fin")
    @Temporal(TemporalType.DATE)
    private Date dateFin;

    @Column(name = "loyer_mensuel", nullable = false)
    private BigDecimal loyerMensuel;

    @Column(name = "caution", nullable = false)
    private BigDecimal caution;

    @Column(name = "date_creation")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutContrat statut;

    @ManyToOne
    @JoinColumn(name = "locataire_id", nullable = false)
    private Locataire locataire;

    @OneToOne
    @JoinColumn(name = "unite_location_id", nullable = false)
    private UniteLocation uniteLocation;

    @OneToMany(mappedBy = "contratLocation", cascade = CascadeType.ALL)
    private List<Paiement> paiements;

    // Constructeurs
    public ContratLocation() {
        this.dateCreation = new Date();
        this.statut = StatutContrat.ACTIF;
    }

    public ContratLocation(Date dateDebut, BigDecimal loyerMensuel, BigDecimal caution,
                           Locataire locataire, UniteLocation uniteLocation) {
        this();
        this.dateDebut = dateDebut;
        this.loyerMensuel = loyerMensuel;
        this.caution = caution;
        this.locataire = locataire;
        this.uniteLocation = uniteLocation;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Date getDateDebut() { return dateDebut; }
    public void setDateDebut(Date dateDebut) { this.dateDebut = dateDebut; }

    public Date getDateFin() { return dateFin; }
    public void setDateFin(Date dateFin) { this.dateFin = dateFin; }

    public BigDecimal getLoyerMensuel() { return loyerMensuel; }
    public void setLoyerMensuel(BigDecimal loyerMensuel) { this.loyerMensuel = loyerMensuel; }

    public BigDecimal getCaution() { return caution; }
    public void setCaution(BigDecimal caution) { this.caution = caution; }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }

    public StatutContrat getStatut() { return statut; }
    public void setStatut(StatutContrat statut) { this.statut = statut; }

    public Locataire getLocataire() { return locataire; }
    public void setLocataire(Locataire locataire) { this.locataire = locataire; }

    public UniteLocation getUniteLocation() { return uniteLocation; }
    public void setUniteLocation(UniteLocation uniteLocation) { this.uniteLocation = uniteLocation; }

    public List<Paiement> getPaiements() { return paiements; }
    public void setPaiements(List<Paiement> paiements) { this.paiements = paiements; }
}