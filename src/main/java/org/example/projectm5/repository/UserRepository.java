package org.example.projectm5.repository;

import org.example.projectm5.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsByPhone(String phone);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

    Optional<User> findByEmail(String email);

    boolean existsByUsernameAndUserIdNot(String username, Long userId);
    boolean existsByPhoneAndUserIdNot(String phone,Long userId );
}
