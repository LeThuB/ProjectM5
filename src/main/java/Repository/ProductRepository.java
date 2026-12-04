package Repository;

import Model.Entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
    @EntityGraph(attributePaths = "category")
    Page<Product> findAll(Pageable pageable);

    boolean existsBySkuAndProductIdNot(String sku,Long id);
    boolean existsBySku(String sku);
    boolean existsByProductname(String productname);
}
