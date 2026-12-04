package Repository;

import Model.Entity.Role;
import Model.Entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByRolename(RoleName roleName);
}
