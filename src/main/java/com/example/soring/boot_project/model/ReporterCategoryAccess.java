package com.example.soring.boot_project.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "reporter_category_access", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"reporter_id","category_id"})
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ReporterCategoryAccess {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reporter_id", nullable = false)
    private Long reporterId;

    @Column(name = "category_id", nullable = false)
    private Long categoryId;
}

