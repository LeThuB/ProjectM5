package org.example.projectm5.model.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AdminProductResponse {

    private Long productId;
    private String productName;
    private String sku;
    private String description;
    private int stockQuantity;
    private BigDecimal unitPrice;
    private String image;

    @JsonFormat(pattern = "dd/MM/yy")
    private LocalDate createdAt;

    @JsonFormat(pattern = "dd/MM/yy")
    private LocalDate updatedAt;

}
