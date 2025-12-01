package com.example.soring.boot_project.contoroller;

import com.example.soring.boot_project.model.CustomField;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fields")
@RequiredArgsConstructor
public class CustomFieldController {

    private final FieldService fieldService;

    @PostMapping("/category/{categoryId}")
    public CustomField createField(@PathVariable Long categoryId, @RequestBody CustomField field) {
        return fieldService.createField(categoryId, field);
    }

    @DeleteMapping("/{id}")
    public void deleteField(@PathVariable Long id) {
        fieldService.deleteField(id);
    }
}


