package org.example.projectm5.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckoutRequest {


    @NotBlank(message = "Ten nguoi nhan khong duoc de trong")
    @Size(max = 100,message = "Ten nguoi nhan toi da 100 ky tu")
    private String receiveName;

    @NotBlank(message = "Ten nguoi nhan khong duoc de trong")
    private String receiveAddress;

    @Pattern(regexp = "^(0[35789])[0-9]{8}$",
            message = "Số điện thoại không đúng định dạng Việt Nam")
    @NotBlank(message = "Sdt không được để trống")
    private String receivePhone;

    private String note;
}
