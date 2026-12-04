package Model.Dto.Request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {


    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    @Size(max = 255, message = "Email tối đa 255 ký tự")
    private String email;

@NotBlank(message = "Username khong duoc de trong")
@Size(min = 6, max = 100,
        message = "Username phải từ 6 đến 100 ký tự")
@Pattern(regexp = "^[a-zA-Z0-9]+$",
        message = "Username chỉ được chứa chữ cái và chữ số")
    private String username;

    @NotBlank(message = "Họ tên không được để trống")
    @Size(max = 100, message = "Họ tên tối đa 100 ký tự")
    private String fullname;


    @NotBlank(message = "Mật khẩu không được để trống")
    private String password;

    @Size(max = 255, message = "Avatar tối đa 255 ký tự")
    private String avatar;


    @Pattern(regexp = "^(0[35789])[0-9]{8}$",
            message = "Số điện thoại không đúng định dạng Việt Nam")
    @NotBlank(message = "Sdt không được để trống")
    private String phone;

    @NotBlank(message = "Địa chỉ không được để trống")
    @Size(max = 255, message = "Địa chỉ tối đa 255 ký tự")
    private String address;

}
