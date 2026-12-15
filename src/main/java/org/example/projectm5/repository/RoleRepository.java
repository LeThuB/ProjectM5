package org.example.projectm5.repository;

import org.example.projectm5.model.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.example.projectm5.model.entity.RoleName;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByRoleName(RoleName roleName);
}
