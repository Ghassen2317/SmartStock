package tn.essat.smartstock.server.domain;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "produits")
public class Produit {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String reference;

  @Column(nullable = false)
  private String designation;

  @Column(nullable = false)
  private String categorie;

  @Column(nullable = false, precision = 12, scale = 2)
  private BigDecimal prixVente;

  @Column(nullable = false)
  private int quantiteStock;

  @Column(nullable = false)
  private int seuilAlerte;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "fournisseur_id", nullable = false)
  private Fournisseur fournisseur;

  public Produit(String reference, String designation, String categorie, BigDecimal prixVente, int quantiteStock,
      int seuilAlerte, Fournisseur fournisseur) {
    this.reference = reference;
    this.designation = designation;
    this.categorie = categorie;
    this.prixVente = prixVente;
    this.quantiteStock = quantiteStock;
    this.seuilAlerte = seuilAlerte;
    this.fournisseur = fournisseur;
  }

  public Produit() {
  }

  public Long getId() {
    return id;
  }

  public String getReference() {
    return reference;
  }

  public void setReference(String reference) {
    this.reference = reference;
  }

  public String getDesignation() {
    return designation;
  }

  public void setDesignation(String designation) {
    this.designation = designation;
  }

  public String getCategorie() {
    return categorie;
  }

  public void setCategorie(String categorie) {
    this.categorie = categorie;
  }

  public BigDecimal getPrixVente() {
    return prixVente;
  }

  public void setPrixVente(BigDecimal prixVente) {
    this.prixVente = prixVente;
  }

  public int getQuantiteStock() {
    return quantiteStock;
  }

  public void setQuantiteStock(int quantiteStock) {
    this.quantiteStock = quantiteStock;
  }

  public int getSeuilAlerte() {
    return seuilAlerte;
  }

  public void setSeuilAlerte(int seuilAlerte) {
    this.seuilAlerte = seuilAlerte;
  }

  public Fournisseur getFournisseur() {
    return fournisseur;
  }

  public void setFournisseur(Fournisseur fournisseur) {
    this.fournisseur = fournisseur;
  }
}
