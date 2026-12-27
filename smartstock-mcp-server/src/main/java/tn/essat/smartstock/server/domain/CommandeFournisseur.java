package tn.essat.smartstock.server.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "commandes_fournisseur")
public class CommandeFournisseur {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "produit_id", nullable = false)
  private Produit produit;

  @Column(nullable = false)
  private int quantite;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private StatutCommande statut;

  @Column(nullable = false)
  private LocalDateTime dateCommande;

  public CommandeFournisseur() {
  }

  public CommandeFournisseur(Produit produit, int quantite, StatutCommande statut, LocalDateTime dateCommande) {
    this.produit = produit;
    this.quantite = quantite;
    this.statut = statut;
    this.dateCommande = dateCommande;
  }

  public Long getId() {
    return id;
  }

  public Produit getProduit() {
    return produit;
  }

  public void setProduit(Produit produit) {
    this.produit = produit;
  }

  public int getQuantite() {
    return quantite;
  }

  public void setQuantite(int quantite) {
    this.quantite = quantite;
  }

  public StatutCommande getStatut() {
    return statut;
  }

  public void setStatut(StatutCommande statut) {
    this.statut = statut;
  }

  public LocalDateTime getDateCommande() {
    return dateCommande;
  }

  public void setDateCommande(LocalDateTime dateCommande) {
    this.dateCommande = dateCommande;
  }
}