package com.example.soring.boot_project.Dto;

import java.util.List;

public class CreateContentTypeDto {
    private String name;
    private Long reporterId;            // optional
    private List<FieldDto> fields;      // فیلدها
}
