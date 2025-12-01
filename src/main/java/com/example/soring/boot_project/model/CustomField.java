package com.example.soring.boot_project.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "custom_fields")
public class CustomField {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fieldName; // مثل title, text, image...

    private String fieldType; // String, Text, Date, Image...

    private boolean nullable;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}

