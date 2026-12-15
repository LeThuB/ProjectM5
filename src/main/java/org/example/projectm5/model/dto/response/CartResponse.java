package org.example.projectm5.model.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class CartResponse {
    private Long cartId;
    private Long productId;
    private String productName;
    private Integer quantity;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt;
}
