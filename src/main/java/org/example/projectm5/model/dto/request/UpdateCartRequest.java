package org.example.projectm5.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class UpdateCartRequest {

    @NotNull(message = "Quantity khong duoc de trong")
    @Min(value = 1, message = "Quantity phai lon hon 0")
    private Integer quantity;
}
