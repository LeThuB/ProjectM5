package org.example.projectm5.repository;

import org.example.projectm5.model.entity.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Long> {
    @EntityGraph(attributePaths = "category")
    @Query(""" 
SELECT p FROM Product p WHERE p.stockQuantity > 0
    AND p.isDeleted = false AND p.category.status = true""")
    Page<Product> findAll(Pageable pageable);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
    SELECT p FROM Product p WHERE p.productId = :id
    AND p.isDeleted = false""")
    Optional<Product> findByIdForUpdate(
            @Param("id") Long id
    );

    @EntityGraph(attributePaths = "category")
    @Query("""
    SELECT p FROM Product p WHERE p.productId = :id
    AND p.isDeleted = false""")
    Optional<Product> findByIdAndNotDeleted(@Param("id") Long id);

    @EntityGraph(attributePaths = "category")
    @Query("SELECT p FROM Product p ")
    Page<Product> findAllProducts(Pageable pageable);

    boolean existsByProductIdAndIsDeletedFalse(Long productId);
    boolean existsByProductNameIgnoreCaseAndIsDeletedFalseAndProductIdNot(String productName, Long productId);
    boolean existsBySkuAndIsDeletedFalseAndProductIdNot(String sku, Long productId);
    boolean existsBySkuAndIsDeletedFalse(String sku);
    boolean existsByProductNameIgnoreCaseAndIsDeletedFalse(String productName);

}
