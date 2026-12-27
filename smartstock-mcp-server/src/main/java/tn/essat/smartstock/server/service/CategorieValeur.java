package tn.essat.smartstock.server.service;

import java.math.BigDecimal;

public record CategorieValeur(
    String categorie, long nombreProduits, int quantiteTotale, BigDecimal valeurTotale) {

}
