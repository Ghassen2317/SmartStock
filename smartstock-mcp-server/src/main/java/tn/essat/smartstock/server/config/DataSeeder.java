package tn.essat.smartstock.server.config;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;
import tn.essat.smartstock.server.domain.Fournisseur;
import tn.essat.smartstock.server.domain.Produit;
import tn.essat.smartstock.server.repository.FournisseurRepository;
import tn.essat.smartstock.server.repository.ProduitRepository;

@Configuration
public class DataSeeder {

  @Bean
  @Transactional
  CommandLineRunner seedSmartStockData(
      FournisseurRepository fournisseurRepository,
      ProduitRepository produitRepository) {
    return args -> {
      if (produitRepository.count() > 0) {
        return;
      }

      Fournisseur f1 = fournisseurRepository.save(new Fournisseur("TechDistri Tunis", "commandes@techdistri.tn", 3));
      Fournisseur f2 = fournisseurRepository.save(new Fournisseur("Maghreb Composants", "ventes@maghrebcomp.tn", 5));
      Fournisseur f3 = fournisseurRepository.save(new Fournisseur("ProNetwork Distribution", "b2b@pronetwork.tn", 4));
      Fournisseur f4 = fournisseurRepository.save(new Fournisseur("StockIT Grossiste", "orders@stockit.tn", 7));

      List<Produit> produits = List.of(
          new Produit("SOU-101", "Souris sans fil ergonomique", "Périphériques", new BigDecimal("45.00"), 14, 5, f1),
          new Produit("SOU-102", "Souris sans fil gaming RGB", "Périphériques", new BigDecimal("89.00"), 0, 4, f1),
          new Produit("SOU-103", "Souris filaire optique USB", "Périphériques", new BigDecimal("22.00"), 25, 6, f1),
          new Produit("CLV-101", "Clavier mécanique AZERTY", "Périphériques", new BigDecimal("165.00"), 12, 4, f1),
          new Produit("CLV-102", "Clavier sans fil compact AZERTY", "Périphériques", new BigDecimal("95.00"), 8, 5, f1),
          new Produit("CLV-103", "Clavier filaire bureautique", "Périphériques", new BigDecimal("35.00"), 3, 5, f1),
          new Produit("ECR-201", "Écran IPS 24 pouces Full HD", "Affichage", new BigDecimal("420.00"), 9, 3, f2),
          new Produit("ECR-202", "Écran 27 pouces QHD 165Hz", "Affichage", new BigDecimal("790.00"), 2, 3, f2),
          new Produit("ECR-203", "Bras articulé double écran", "Affichage", new BigDecimal("130.00"), 11, 4, f2),
          new Produit("SSD-301", "SSD NVMe 1To PCIe 4.0", "Stockage", new BigDecimal("210.00"), 18, 5, f2),
          new Produit("SSD-302", "SSD SATA 512Go", "Stockage", new BigDecimal("115.00"), 0, 4, f2),
          new Produit("HDD-303", "Disque dur externe USB 2To", "Stockage", new BigDecimal("195.00"), 7, 3, f4),
          new Produit("RAM-401", "Mémoire DDR5 16Go 5600MHz", "Composants", new BigDecimal("155.00"), 16, 6, f2),
          new Produit("RAM-402", "Mémoire DDR4 8Go 3200MHz", "Composants", new BigDecimal("68.00"), 4, 5, f2),
          new Produit("CPU-403", "Processeur 6 cœurs AM5", "Composants", new BigDecimal("540.00"), 6, 2, f4),
          new Produit("GPU-404", "Carte graphique 12Go GDDR6", "Composants", new BigDecimal("1150.00"), 1, 2, f4),
          new Produit("NET-501", "Routeur Wi-Fi 6 double bande", "Réseau", new BigDecimal("240.00"), 10, 3, f3),
          new Produit("NET-502", "Switch manageable 8 ports Gigabit", "Réseau", new BigDecimal("185.00"), 5, 3, f3),
          new Produit("NET-503", "Câble RJ45 Cat6A 10m", "Réseau", new BigDecimal("28.00"), 30, 10, f3),
          new Produit("AUD-601", "Casque micro USB antibruit", "Audio", new BigDecimal("145.00"), 8, 4, f1),
          new Produit("AUD-602", "Webcam Full HD autofocus", "Audio", new BigDecimal("120.00"), 0, 3, f3),
          new Produit("ONDU-701", "Onduleur line-interactive 1000VA", "Alimentation", new BigDecimal("290.00"), 6, 2,
              f4),
          new Produit("CAB-702", "Adaptateur USB-C vers HDMI 4K", "Accessoires", new BigDecimal("49.00"), 20, 6, f1),
          new Produit("HUB-703", "Hub USB-C 7 ports PD 100W", "Accessoires", new BigDecimal("110.00"), 5, 4, f4),
          new Produit("TAP-704", "Tapis de souris XXL antiglisse", "Accessoires", new BigDecimal("39.00"), 22, 6, f1));

      produitRepository.saveAll(produits);
    };
  }
}