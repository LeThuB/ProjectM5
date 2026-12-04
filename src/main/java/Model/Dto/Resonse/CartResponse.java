package Model.Dto.Resonse;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class CartResponse {

    private Long productId;
    private String productName;
    private Integer quantity;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate createdAt;
}
