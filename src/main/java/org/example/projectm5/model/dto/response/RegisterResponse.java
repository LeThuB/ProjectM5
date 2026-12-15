package org.example.projectm5.model.dto.response;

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
