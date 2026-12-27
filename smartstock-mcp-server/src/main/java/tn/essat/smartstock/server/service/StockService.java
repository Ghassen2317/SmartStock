package tn.essat.smartstock.server.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.essat.smartstock.server.domain.CommandeFournisseur;
import tn.essat.smartstock.server.domain.Mouvement;
import tn.essat.smartstock.server.domain.Produit;
import tn.essat.smartstock.server.domain.StatutCommande;
import tn.essat.smartstock.server.domain.TypeMouvement;
import tn.essat.smartstock.server.repository.CommandeFournisseurRepository;
import tn.essat.smartstock.server.repository.MouvementRepository;
import tn.essat.smartstock.server.repository.ProduitRepository;

@Service
public class StockService {

  private final ProduitRepository produitRepository;
  private final MouvementRepository mouvementRepository;
  private final CommandeFournisseurRepository commandeRepository;

  public StockService(
      ProduitRepository produitRepository,
      MouvementRepository mouvementRepository,
      CommandeFournisseurRepository commandeRepository) {
    this.produitRepository = produitRepository;
    this.mouvementRepository = mouvementRepository;
    this.commandeRepository = commandeRepository;
  }

  @Transactional(readOnly = true)
  public List<Produit> rechercherProduits(String motCle, String categorie) {
    String cleanMotCle = motCle == null ? "" : motCle.trim();
    String cleanCategorie = categorie == null ? "" : categorie.trim();
    return produitRepository.rechercher(cleanMotCle, cleanCategorie);
  }

  @Transactional
  public OperationResultat enregistrerVente(String reference, int quantite) {
    if (reference == null || reference.isBlank()) {
      return OperationResultat.erreur("La référence du produit est obligatoire.");
    }
    if (quantite <= 0) {
      return OperationResultat.erreur("La quantité vendue doit être strictement positive.");
    }

    Produit produit = produitRepository.findByReferenceIgnoreCase(reference.trim()).orElse(null);
    if (produit == null) {
      return OperationResultat.erreur("Aucun produit trouvé avec la référence " + reference.trim() + ".");
    }

    if (quantite > produit.getQuantiteStock()) {
      return OperationResultat.erreur(
          "Vente refusée : stock insuffisant pour " + produit.getReference()
              + " (" + produit.getDesignation() + "). Stock disponible : "
              + produit.getQuantiteStock() + ", quantité demandée : " + quantite + ".");
    }

    produit.setQuantiteStock(produit.getQuantiteStock() - quantite);
    produitRepository.save(produit);

    Mouvement mouvement = new Mouvement(produit, TypeMouvement.SORTIE, quantite, LocalDateTime.now());
    mouvementRepository.save(mouvement);

    return OperationResultat.ok(
        "Vente enregistrée : " + quantite + " x " + produit.getReference()
            + " (" + produit.getDesignation() + "). Nouveau stock : "
            + produit.getQuantiteStock() + ".");
  }

  @Transactional(readOnly = true)
  public List<Produit> produitsEnAlerte() {
    return produitRepository.findProduitsEnAlerte();
  }

  @Transactional
  public OperationResultat passerCommande(String reference, int quantite) {
    if (reference == null || reference.isBlank()) {
      return OperationResultat.erreur("La référence du produit est obligatoire.");
    }
    if (quantite <= 0) {
      return OperationResultat.erreur("La quantité à commander doit être strictement positive.");
    }

    Produit produit = produitRepository.findByReferenceIgnoreCase(reference.trim()).orElse(null);
    if (produit == null) {
      return OperationResultat.erreur("Aucun produit trouvé avec la référence " + reference.trim() + ".");
    }

    boolean commandeEnAttenteExiste = commandeRepository.existsByProduitIdAndStatut(
        produit.getId(),
        StatutCommande.EN_ATTENTE);
    if (commandeEnAttenteExiste) {
      return OperationResultat.erreur(
          "Commande refusée : une commande EN_ATTENTE existe déjà pour "
              + produit.getReference() + " (" + produit.getDesignation() + ").");
    }

    CommandeFournisseur commande = new CommandeFournisseur(
        produit,
        quantite,
        StatutCommande.EN_ATTENTE,
        LocalDateTime.now());
    CommandeFournisseur saved = commandeRepository.save(commande);

    return OperationResultat.ok(
        "Commande fournisseur #" + saved.getId() + " créée (EN_ATTENTE) pour "
            + quantite + " x " + produit.getReference()
            + " (" + produit.getDesignation() + ") auprès de "
            + produit.getFournisseur().getNom() + ".");
  }

  @Transactional
  public OperationResultat receptionnerCommande(Long commandeId) {
    if (commandeId == null || commandeId <= 0) {
      return OperationResultat.erreur("L'identifiant de commande doit être un entier positif.");
    }

    CommandeFournisseur commande = commandeRepository.findById(commandeId).orElse(null);
    if (commande == null) {
      return OperationResultat.erreur("Aucune commande fournisseur trouvée avec l'identifiant #" + commandeId + ".");
    }

    if (commande.getStatut() == StatutCommande.RECUE) {
      return OperationResultat.erreur("La commande #" + commandeId + " est déjà marquée RECUE.");
    }

    Produit produit = commande.getProduit();
    commande.setStatut(StatutCommande.RECUE);
    commandeRepository.save(commande);

    produit.setQuantiteStock(produit.getQuantiteStock() + commande.getQuantite());
    produitRepository.save(produit);

    Mouvement mouvement = new Mouvement(
        produit,
        TypeMouvement.ENTREE,
        commande.getQuantite(),
        LocalDateTime.now());
    mouvementRepository.save(mouvement);

    return OperationResultat.ok(
        "Commande #" + commande.getId() + " réceptionnée (RECUE). Stock de "
            + produit.getReference() + " augmenté de +" + commande.getQuantite()
            + " (nouveau stock : " + produit.getQuantiteStock() + ").");
  }

  @Transactional(readOnly = true)
  public ValeurStockResume valeurStock() {
    List<Produit> produits = produitRepository.findAllWithFournisseur();

    Map<String, List<Produit>> parCategorieMap = produits.stream()
        .collect(Collectors.groupingBy(Produit::getCategorie));

    List<CategorieValeur> categories = parCategorieMap.entrySet().stream()
        .map(entry -> {
          String cat = entry.getKey();
          List<Produit> items = entry.getValue();
          int qteTotale = items.stream().mapToInt(Produit::getQuantiteStock).sum();
          BigDecimal valCat = items.stream()
              .map(p -> p.getPrixVente().multiply(BigDecimal.valueOf(p.getQuantiteStock())))
              .reduce(BigDecimal.ZERO, BigDecimal::add);
          return new CategorieValeur(cat, items.size(), qteTotale, valCat);
        })
        .sorted(Comparator.comparing(CategorieValeur::categorie))
        .toList();

    BigDecimal total = categories.stream()
        .map(CategorieValeur::valeurTotale)
        .reduce(BigDecimal.ZERO, BigDecimal::add);

    return new ValeurStockResume(total, categories);
  }
}