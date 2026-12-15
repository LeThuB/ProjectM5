package org.example.projectm5.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChangePassRequest {

    @NotBlank(message = "Mật khẩu không được để trống")
    private String oldPassword;

    @NotBlank(message = "Mật khẩu không được để trống")
    private String newPassword;

    @NotBlank(message = "Nhap lai mat khau moi")
    private String confirmPassword;
}
