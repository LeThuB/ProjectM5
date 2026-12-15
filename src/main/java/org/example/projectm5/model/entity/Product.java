package org.example.projectm5.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Product {


@Id
@GeneratedValue(strategy =GenerationType.IDENTITY)
@Column(name = "product_id")
private Long productId;

@Column(nullable = false, unique = true)
private String sku;

@Column(name = "product_name", nullable = false, unique = true, length = 100)
private String productName;


private String description;

@Column(name = "unit_price", precision = 10, scale = 2)
private BigDecimal unitPrice;

@Column(name = "stock_quantity", nullable = false)
private int stockQuantity;


private String image;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "category_id", nullable = false)
private Category category;

@Column(name = "created_at", updatable = false)
@CreationTimestamp
private LocalDate createdAt;

@Column(name = "updated_at")
private LocalDate updatedAt;
@PreUpdate
public void onUpdate(){this.updatedAt = LocalDate.now();}

    @Column(nullable = false)
    @Builder.Default
    private Boolean isDeleted = false;

    //luu lai admin them sp
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

//lua admin sua
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    private User updatedBy;

}