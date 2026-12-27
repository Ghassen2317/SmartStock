package tn.essat.smartstock.server.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import tn.essat.smartstock.server.domain.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    Optional<Produit> findByReferenceIgnoreCase(String reference);

    @Query("""
            SELECT p FROM Produit p
            JOIN FETCH p.fournisseur
            WHERE (:motCle IS NULL OR :motCle = '' OR LOWER(p.designation) LIKE LOWER(CONCAT('%', :motCle, '%')) OR LOWER(p.reference) LIKE LOWER(CONCAT('%', :motCle, '%')))
            AND (:categorie IS NULL OR :categorie = '' OR LOWER(p.categorie) LIKE LOWER(CONCAT('%', :categorie, '%')))
            """)
    List<Produit> rechercher(@Param("motCle") String motCle, @Param("categorie") String categorie);

    @Query("""
            SELECT p FROM Produit p JOIN FETCH p.fournisseur WHERE p.quantiteStock <= p.seuilAlerte
            """)
    List<Produit> findProduitsEnAlerte();

    @Query("SELECT p FROM Produit p JOIN FETCH p.fournisseur")
    List<Produit> findAllWithFournisseur();

}
