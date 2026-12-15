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
public class AccountUpdateRequest {

    @NotBlank(message = "Username khong duoc de trong")
    @Size(min = 6, max = 100,
            message = "Username phải từ 6 đến 100 ký tự")
    @Pattern(regexp = "^[a-zA-Z0-9]+$",
            message = "Username chỉ được chứa chữ cái và chữ số")
    private String username;

    @NotBlank(message = "Họ tên không được để trống")
    @Size(max = 100, message = "Họ tên tối đa 100 ký tự")
    private String fullname;

    @Size(max = 255, message = "Avatar tối đa 255 ký tự")
    private String avatar;


    @NotBlank(message = "Địa chỉ không được để trống")
    @Size(max = 255, message = "Địa chỉ tối đa 255 ký tự")
    private String address;
}
