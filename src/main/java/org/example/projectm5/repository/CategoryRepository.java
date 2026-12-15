package org.example.projectm5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.example.projectm5.model.entity.Category;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByCategoryIdAndStatusTrue(Long categoryId);}
