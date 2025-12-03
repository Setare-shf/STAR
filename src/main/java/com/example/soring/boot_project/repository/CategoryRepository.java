package com.example.soring.boot_project.repository;
import com.example.soring.boot_project.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);
    Optional<Category> findByTableName(String tableName);
}

