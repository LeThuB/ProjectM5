package org.example.projectm5.model.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest {

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(max = 100, message = "Tên sản phẩm tối đa 100 ký tự")
    private String productName;

    @NotBlank(message = "Sku không được để trống")
    private String sku;

    private String description;

    // Đơn giá
    @NotNull(message = "Đơn giá không được để trống")
    @DecimalMin(value = "0.0", inclusive = false,//khong chap nhan gia tri 0
            message = "Đơn giá phải lớn hơn 0")
    @Digits(integer = 8, fraction = 2,
            message = "Đơn giá tối đa 10 chữ số và 2 chữ số thập phân")
    private BigDecimal unitPrice;

    // Số lượng tồn kho
    @NotNull(message = "Số lượng tồn kho không được để trống")
    @Min(value = 0, message = "Số lượng tồn kho phải >= 0")
    private Integer stockQuantity;

    // Hình ảnh
    private String image;

    // Mã danh mục
    @NotNull(message = "Danh mục không được để trống")
    private Long categoryId;
}
