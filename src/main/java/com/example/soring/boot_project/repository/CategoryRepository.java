package com.example.soring.boot_project.repository;


import com.example.soring.boot_project.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}

