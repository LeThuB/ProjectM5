package projectM5.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import projectM5.model.entity.Address;

public interface AddressRepository extends JpaRepository<Address,Long> {
    @EntityGraph(attributePaths = "user")
    boolean existsByUserUserIdAndFullAddressIgnoreCase(Long userId, String fullAddress);
}
