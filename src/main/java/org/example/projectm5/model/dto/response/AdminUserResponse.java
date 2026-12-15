package org.example.projectm5.model.dto.response;

import org.example.projectm5.model.entity.Role;
import lombok.*;

import java.util.Set;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminUserResponse {

    private Long id;
    private String username;
    private String email;
    private String fullName;
    private String avatar;
    private String address;
    private String phone;
    private Set<Role> roles;
    private Boolean status;
    private Boolean isDeleted;
}
