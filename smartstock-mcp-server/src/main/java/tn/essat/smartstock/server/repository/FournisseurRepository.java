package tn.essat.smartstock.server.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.essat.smartstock.server.domain.Fournisseur;

public interface FournisseurRepository extends JpaRepository<Fournisseur, Long> {

  Optional<Fournisseur> findByNomIgnoreCase(String nom);

}
