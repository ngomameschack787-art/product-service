package ga.esiitech.productservice.repository;

import ga.esiitech.productservice.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Long> {

    // Requête JPQL : on écrit "Product" et "p.name" (classe et attributs Java), pas les noms de latable SQL
    @Query("SELECT p FROM Product p " +
            "WHERE LOWER(p.name) LIKE LOWER(:keyword) OR LOWER(p.description) LIKE LOWER(:keyword) " +
            "ORDER BY p.name")
    Page<Product> search(@Param("keyword") String keyword, Pageable pageable);

    // Méthode dérivée : Spring Data devine la requête à partir du nom.
    // findBy + Category + Id  ->  where category_id = ?
    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);

    // Compte les produits d'une catégorie.
    long countByCategoryId(Long categoryId);
}
