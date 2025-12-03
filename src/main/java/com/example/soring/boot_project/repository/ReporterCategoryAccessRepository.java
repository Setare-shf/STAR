package com.example.soring.boot_project.repository;
import com.example.soring.boot_project.model.ReporterCategoryAccess;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ReporterCategoryAccessRepository extends JpaRepository<ReporterCategoryAccess, Long> {
    List<ReporterCategoryAccess> findByReporterId(Long reporterId);
    boolean existsByReporterIdAndCategoryId(Long reporterId, Long categoryId);
    List<ReporterCategoryAccess> findByCategoryId(Long categoryId);
}

