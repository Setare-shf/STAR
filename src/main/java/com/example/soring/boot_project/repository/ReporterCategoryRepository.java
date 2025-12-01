package com.example.soring.boot_project.repository;

import com.example.soring.boot_project.model.ReporterCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReporterCategoryRepository extends JpaRepository<ReporterCategory, Long> {
    List<ReporterCategory> findByReporterId(Long reporterId);
}

