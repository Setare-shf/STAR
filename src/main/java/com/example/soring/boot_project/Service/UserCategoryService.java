package com.example.soring.boot_project.Service;

import com.example.soring.boot_project.Dto.AssignCategoriesDto;
import com.example.soring.boot_project.model.Category;
import com.example.soring.boot_project.model.ReporterCategory;
import com.example.soring.boot_project.model.User;
import com.example.soring.boot_project.repository.CategoryRepository;
import com.example.soring.boot_project.repository.ReporterCategoryRepository;
import com.example.soring.boot_project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserCategoryService {

    private final ReporterCategoryRepository reporterCategoryRepo;
    private final UserRepository userRepo;
    private final CategoryRepository categoryRepo;

    public void assignCategories(Long userId, AssignCategoriesDto dto) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // پاک کردن دسترسی‌های قبلی
        reporterCategoryRepo.deleteAll(reporterCategoryRepo.findByReporterId(userId));

        // اضافه کردن جدید
        for (Long catId : dto.getCategoryIds()) {
            Category c = categoryRepo.findById(catId)
                    .orElseThrow(() -> new RuntimeException("Category not found"));

            ReporterCategory rc = new ReporterCategory();
            rc.setReporter(user);
            rc.setCategory(c);
            reporterCategoryRepo.save(rc);
        }
    }
}

