package com.example.soring.boot_project.repository;
import com.example.soring.boot_project.model.CategoryAccess;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryAccessRepository extends JpaRepository<CategoryAccess, Long> {
    List<CategoryAccess> findByUserId(Long userId);
    List<CategoryAccess> findByCategoryId(Long categoryId);
}

