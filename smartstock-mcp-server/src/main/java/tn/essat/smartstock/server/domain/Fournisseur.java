package tn.essat.smartstock.server.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "fournisseurs")
public class Fournisseur {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String nom;

  @Column(nullable = false)
  private String email;

  @Column(nullable = false)
  private int delaiLivraisonJours;

  public Fournisseur() {
  }

  public Fournisseur(String nom, String email, int delaiLivraisonJours) {
    this.nom = nom;
    this.email = email;
    this.delaiLivraisonJours = delaiLivraisonJours;
  }

  public Long getId() {
    return id;
  }

  public String getNom() {
    return nom;
  }

  public void setNom(String nom) {
    this.nom = nom;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public int getDelaiLivraisonJours() {
    return delaiLivraisonJours;
  }

  public void setDelaiLivraisonJours(int delaiLivraisonJours) {
    this.delaiLivraisonJours = delaiLivraisonJours;
  }
}