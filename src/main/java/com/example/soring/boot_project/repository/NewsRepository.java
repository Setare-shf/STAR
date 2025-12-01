package com.example.soring.boot_project.repository;

import com.example.soring.boot_project.model.News;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NewsRepository extends JpaRepository<News, Long> {
    List<News> findByReporterId(Long reporterId);
    List<News> findByCategoryId(Long categoryId);
}

