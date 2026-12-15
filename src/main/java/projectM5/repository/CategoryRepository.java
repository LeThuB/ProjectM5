package projectM5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import projectM5.model.entity.Category;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByCategoryIdAndStatusTrue(Long categoryId);}
