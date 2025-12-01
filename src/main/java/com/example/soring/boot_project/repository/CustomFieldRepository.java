package com.example.soring.boot_project.repository;

import com.example.soring.boot_project.model.CustomField;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomFieldRepository extends JpaRepository<CustomField, Long> {
}
