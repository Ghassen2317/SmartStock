package tn.essat.smartstock.server.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.essat.smartstock.server.domain.CommandeFournisseur;
import tn.essat.smartstock.server.domain.StatutCommande;

public interface CommandeFournisseurRepository extends JpaRepository<CommandeFournisseur, Long> {

  boolean existsByProduitIdAndStatut(Long produitId, StatutCommande statut);

  Optional<CommandeFournisseur> findByIdAndStatut(Long id, StatutCommande statut);

}
