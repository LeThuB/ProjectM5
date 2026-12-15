package org.example.projectm5.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "shopping_cart",
        uniqueConstraints = {@UniqueConstraint(
                        columnNames = {"user_id", "product_id"})}
)
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ShoppingCart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "created_at", updatable = false)
    private LocalDate createdAt = LocalDate.now();
}
