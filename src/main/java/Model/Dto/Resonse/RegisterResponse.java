package Model.Dto.Resonse;

import jakarta.validation.constraints.Size;
import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterResponse {

    private Long id;
    private String username;
    private String email;
    private String fullName;
    private String avatar;
    private String address;
    private String phone;

}
