package com.example.soring.boot_project.Service;

import com.example.soring.boot_project.Dto.CreateCategoryDto;
import com.example.soring.boot_project.model.Category;
import com.example.soring.boot_project.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class CategoryService {

    private final CategoryRepository categoryRepository;

    public Category createCategory(CreateCategoryDto dto) {
        Category c = new Category();
        c.setName(dto.getName());
        c.setDescription(dto.getDescription());
        return categoryRepository.save(c);
    }

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }

}
