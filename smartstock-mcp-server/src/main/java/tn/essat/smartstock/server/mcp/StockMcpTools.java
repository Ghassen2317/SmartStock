package tn.essat.smartstock.server.mcp;

import java.util.List;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import tn.essat.smartstock.server.domain.Produit;
import tn.essat.smartstock.server.service.OperationResultat;
import tn.essat.smartstock.server.service.StockService;
import tn.essat.smartstock.server.service.ValeurStockResume;

@Component
public class StockMcpTools {

  private final StockService stockService;

  public StockMcpTools(StockService stockService) {
    this.stockService = stockService;
  }

  @McpTool(name = "rechercherProduits", description = "Recherche des produits par mot-clé (référence ou désignation) ou par catégorie, avec la quantité en stock.")
  public List<ProduitResume> rechercherProduits(
      @McpToolParam(description = "Mot-clé de recherche (référence ou désignation), optionnel", required = false) String motCle,
      @McpToolParam(description = "Catégorie de produit (ex. Périphériques, Affichage, Stockage), optionnelle", required = false) String categorie) {

    return stockService.rechercherProduits(motCle, categorie).stream().map(ProduitResume::from).toList();
  }

  @McpTool(name = "enregistrerVente", description = "Enregistre une sortie de stock (vente) pour un produit identifié par sa référence et une quantité.")
  public OperationResultat enregistrerVente(
      @McpToolParam(description = "Référence exacte du produit (ex. CLV-102)", required = true) String reference,
      @McpToolParam(description = "Quantité vendue (entier strictement positif)", required = true) int quantite) {
    return stockService.enregistrerVente(reference, quantite);
  }

  @McpTool(name = "produitsEnAlerte", description = "Liste les produits dont la quantité en stock est inférieure ou égale au seuil d'alerte (incluant les ruptures).")
  public List<ProduitResume> produitsEnAlerte() {
    return stockService.produitsEnAlerte().stream()
        .map(ProduitResume::from)
        .toList();
  }

  @McpTool(name = "passerCommande", description = "Crée une commande fournisseur (EN_ATTENTE) pour un produit identifié par sa référence et une quantité.")
  public OperationResultat passerCommande(
      @McpToolParam(description = "Référence exacte du produit", required = true) String reference,
      @McpToolParam(description = "Quantité à commander (entier strictement positif)", required = true) int quantite) {
    return stockService.passerCommande(reference, quantite);
  }

  @McpTool(name = "receptionnerCommande", description = "Marque une commande fournisseur comme RECUE, augmente le stock du produit et enregistre un mouvement ENTREE.")
  public OperationResultat receptionnerCommande(
      @McpToolParam(description = "Identifiant numérique de la commande fournisseur à réceptionner", required = true) Long commandeId) {
    return stockService.receptionnerCommande(commandeId);
  }

  @McpTool(name = "valeurStock", description = "Calcule la valeur totale du stock et sa répartition par catégorie.")
  public ValeurStockResume valeurStock() {
    return stockService.valeurStock();
  }

  public record ProduitResume(
      Long id,
      String reference,
      String designation,
      String categorie,
      java.math.BigDecimal prixVente,
      int quantiteStock,
      int seuilAlerte,
      String fournisseur) {
    static ProduitResume from(Produit p) {
      return new ProduitResume(
          p.getId(),
          p.getReference(),
          p.getDesignation(),
          p.getCategorie(),
          p.getPrixVente(),
          p.getQuantiteStock(),
          p.getSeuilAlerte(),
          p.getFournisseur().getNom());
    }
  }
}
