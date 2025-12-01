package com.example.soring.boot_project.Dto;

import java.util.Map;

public class FieldDto {
    private String displayName;   // "عنوان"
    private String columnName;    // "title"  (sql-safe name recommended)
    private String type;          // STRING, TEXT, IMAGE, NUMBER, DATE, BOOLEAN, JSON
    private boolean required;
    private Map<String,Object> options; // برای SELECT یا validation
}
