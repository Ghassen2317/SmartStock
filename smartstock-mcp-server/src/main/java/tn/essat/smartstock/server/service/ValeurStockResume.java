package tn.essat.smartstock.server.service;

import java.math.BigDecimal;
import java.util.List;

public record ValeurStockResume(
    BigDecimal valeurTotale, List<CategorieValeur> parCategorie) {

}
