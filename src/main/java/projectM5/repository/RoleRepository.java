package projectM5.repository;

import projectM5.model.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import projectM5.model.entity.RoleName;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByRoleName(RoleName roleName);
}
