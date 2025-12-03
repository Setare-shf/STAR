package com.example.soring.boot_project.contoroller;
import com.example.soring.boot_project.model.Category;
import com.example.soring.boot_project.model.ReporterCategoryAccess;
import com.example.soring.boot_project.model.User;
import com.example.soring.boot_project.repository.ReporterCategoryAccessRepository;
import com.example.soring.boot_project.repository.UserRepository;
import com.example.soring.boot_project.repository.CategoryRepository;
import com.example.soring.boot_project.Service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final CategoryService categoryService;
    private final CategoryRepository categoryRepository;
    private final ReporterCategoryAccessRepository accessRepository;
    private final UserRepository userRepository;

    public AdminController(CategoryService categoryService,
                           CategoryRepository categoryRepository,
                           ReporterCategoryAccessRepository accessRepository,
                           UserRepository userRepository) {
        this.categoryService = categoryService;
        this.categoryRepository = categoryRepository;
        this.accessRepository = accessRepository;
        this.userRepository = userRepository;
    }

    // create category -> builds actual DB table
    @PreAuthorize("hasAuthority('ROLE_SUPER_ADMIN')")
    @PostMapping("/category")
    public ResponseEntity<?> createCategory(@RequestBody Category dto) {
        Category created = categoryService.createCategory(dto.getName());
        return ResponseEntity.ok(created);
    }

    @PreAuthorize("hasAuthority('ROLE_SUPER_ADMIN')")
    @DeleteMapping("/category/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok("Category deleted");
    }

    @PreAuthorize("hasAuthority('ROLE_SUPER_ADMIN')")
    @PostMapping("/grant")
    public ResponseEntity<?> grantAccess(@RequestParam Long reporterId, @RequestParam Long categoryId) {
        // validate
        User u = userRepository.findById(reporterId).orElseThrow(() -> new IllegalArgumentException("reporter not found"));
        if (!categoryRepository.existsById(categoryId)) throw new IllegalArgumentException("category not found");

        ReporterCategoryAccess rca = ReporterCategoryAccess.builder()
                .reporterId(reporterId)
                .categoryId(categoryId)
                .build();
        ReporterCategoryAccess saved = accessRepository.save(rca);
        return ResponseEntity.ok(saved);
    }

    @PreAuthorize("hasAuthority('ROLE_SUPER_ADMIN')")
    @DeleteMapping("/revoke")
    public ResponseEntity<?> revokeAccess(@RequestParam Long reporterId, @RequestParam Long categoryId) {
        accessRepository.findByReporterId(reporterId).stream()
                .filter(a -> a.getCategoryId().equals(categoryId))
                .findFirst()
                .ifPresent(accessRepository::delete);
        return ResponseEntity.ok("revoked");
    }

    @PreAuthorize("hasAuthority('ROLE_SUPER_ADMIN')")
    @GetMapping("/categories")
    public ResponseEntity<?> listCategories() {
        List<Category> all = categoryRepository.findAll();
        return ResponseEntity.ok(all);
    }
}



