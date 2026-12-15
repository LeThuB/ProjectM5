package org.example.projectm5.repository;

import org.example.projectm5.model.entity.ShoppingCart;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<ShoppingCart,Long> {
   //xem gio hang theo nguoi dung
   @EntityGraph(attributePaths = "product")
    List<ShoppingCart> findByUserUserId(Long userId);

    @EntityGraph(attributePaths = {"user", "product"})
    Optional<ShoppingCart> findByUserUserIdAndProductProductId(
            Long userId, Long productId);

    @EntityGraph(attributePaths = "product")
    Optional<ShoppingCart> findByCartIdAndUserUserId(Long cartId, Long userId);

    void deleteByUserUserId(Long userId);
}
