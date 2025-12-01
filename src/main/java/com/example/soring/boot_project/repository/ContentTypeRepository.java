package com.example.soring.boot_project.repository;

import com.example.soring.boot_project.model.ContentType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContentTypeRepository extends JpaRepository<ContentType, Long> {
    List<ContentType> findByReporterId(Long reporterId);
}

