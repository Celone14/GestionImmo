package com.immo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "unites_location")
public class UniteLocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_unite", nullable = false)
    private String numeroUnite;

    @Column(name = "nombre_pieces")
    private Integer nombrePieces;

    private BigDecimal superficie;

    @Column(name = "loyer_mensuel", nullable = false)
    private BigDecimal loyerMensuel;

    @Column(length = 1000)
    private String description;

    @Column(name = "est_disponible")
    private Boolean estDisponible = true;

    @ManyToOne
    @JoinColumn(name = "immeuble_id", nullable = false)
    private Immeuble immeuble;

    @OneToOne(mappedBy = "uniteLocation")
    private ContratLocation contratLocation;

    // Constructeurs
    public UniteLocation() {}

    public UniteLocation(String numeroUnite, BigDecimal loyerMensuel, Immeuble immeuble) {
        this.numeroUnite = numeroUnite;
        this.loyerMensuel = loyerMensuel;
        this.immeuble = immeuble;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumeroUnite() { return numeroUnite; }
    public void setNumeroUnite(String numeroUnite) { this.numeroUnite = numeroUnite; }

    public Integer getNombrePieces() { return nombrePieces; }
    public void setNombrePieces(Integer nombrePieces) { this.nombrePieces = nombrePieces; }

    public BigDecimal getSuperficie() { return superficie; }
    public void setSuperficie(BigDecimal superficie) { this.superficie = superficie; }

    public BigDecimal getLoyerMensuel() { return loyerMensuel; }
    public void setLoyerMensuel(BigDecimal loyerMensuel) { this.loyerMensuel = loyerMensuel; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getEstDisponible() { return estDisponible; }
    public void setEstDisponible(Boolean estDisponible) { this.estDisponible = estDisponible; }

    public Immeuble getImmeuble() { return immeuble; }
    public void setImmeuble(Immeuble immeuble) { this.immeuble = immeuble; }

    public ContratLocation getContratLocation() { return contratLocation; }
    public void setContratLocation(ContratLocation contratLocation) {
        this.contratLocation = contratLocation;
    }
}