package tn.essat.smartstock.server.domain;

import java.time.LocalDateTime;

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

@Entity
@Table(name = "mouvements")
public class Mouvement {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "produit_id", nullable = false)
  private Produit produit;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private TypeMouvement type;

  @Column(nullable = false)
  private int quantite;

  @Column(nullable = false)
  private LocalDateTime date;

  public Mouvement() {
  }

  public Mouvement(Produit produit, TypeMouvement type, int quantite, LocalDateTime date) {
    this.produit = produit;
    this.type = type;
    this.quantite = quantite;
    this.date = date;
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

  public TypeMouvement getType() {
    return type;
  }

  public void setType(TypeMouvement type) {
    this.type = type;
  }

  public int getQuantite() {
    return quantite;
  }

  public void setQuantite(int quantite) {
    this.quantite = quantite;
  }

  public LocalDateTime getDate() {
    return date;
  }

  public void setDate(LocalDateTime date) {
    this.date = date;
  }

}
