package com.example.soring.boot_project.contoroller;
import com.example.soring.boot_project.Dto.AssignCategoriesDto;
import com.example.soring.boot_project.Dto.CreateCategoryDto;
import com.example.soring.boot_project.Service.CategoryService;
import com.example.soring.boot_project.Service.UserCategoryService;
import com.example.soring.boot_project.model.Role;
import com.example.soring.boot_project.model.User;
import com.example.soring.boot_project.repository.RoleRepository;
import com.example.soring.boot_project.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final CategoryService categoryService;
    private final UserCategoryService userCategoryService;



    //constructor
    public UserController(UserRepository userRepository,
                          RoleRepository roleRepository,
                          BCryptPasswordEncoder bCryptPasswordEncoder,
                          CategoryService categoryService,
                          UserCategoryService userCategoryService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.categoryService = categoryService;
        this.userCategoryService = userCategoryService;
    }


    // super admin فقط میتونه اضافه کنه
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @PostMapping("/super/add")
    public User addUser(@RequestBody User user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword())); // رمزنگاری رمز عبور

        if (user.getRoles() != null) {
            Set<Role> roles = user.getRoles().stream()
                    .map(r -> roleRepository.findByName("ROLE_" + r.getName())) // اضافه کردن پیشوند
                    .collect(Collectors.toSet());
            user.setRoles(roles);
        }

        return userRepository.save(user);
    }

    //حذف کاربر
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @DeleteMapping("/super/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "User deleted successfully!";
    }

    //ادیت کاربر توسط superadmin
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @PutMapping("/super/change-password/{id}")
    public String changePassword(@PathVariable Long id, @RequestBody Map<String, String> request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String newPassword = request.get("newPassword");
        String confirmPassword = request.get("confirmPassword");

        if (newPassword == null || newPassword.isEmpty()) {
            throw new RuntimeException("Password cannot be empty");
        }

        if (!newPassword.equals(confirmPassword)) {
            throw new RuntimeException("Passwords do not match");
        }

        user.setPassword(bCryptPasswordEncoder.encode(newPassword));
        userRepository.save(user);

        return "Password updated successfully";
    }
    //ادیت کاربر توسط خود کاربر
    @PutMapping("/change-password")
    public String userChangePassword(@RequestBody Map<String, String> request) {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String oldPassword = request.get("oldPassword");
        String newPassword = request.get("newPassword");
        String confirmPassword = request.get("confirmPassword");

        // چک کردن رمز فعلی
        if (!bCryptPasswordEncoder.matches(oldPassword, user.getPassword())) {
            throw new RuntimeException("Old password is incorrect");
        }

        // چک کردن خالی نبودن
        if (newPassword == null || newPassword.isEmpty()) {
            throw new RuntimeException("New password cannot be empty");
        }

        // چک کردن یکسان بودن
        if (!newPassword.equals(confirmPassword)) {
            throw new RuntimeException("Passwords do not match");
        }

        user.setPassword(bCryptPasswordEncoder.encode(newPassword));
        userRepository.save(user);

        return "Password changed successfully";
    }


    //نمایش کاربران
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        try {
            List<User> users = userRepository.findAll();
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/categories")
    public ResponseEntity<?> createCategory(@RequestBody CreateCategoryDto dto) {
        return ResponseEntity.ok(categoryService.createCategory(dto));
    }

    @PostMapping("/users/{id}/assign-categories")
    public ResponseEntity<?> assignCategories(
            @PathVariable Long id,
            @RequestBody AssignCategoriesDto dto
    ) {
        userCategoryService.assignCategories(id, dto);
        return ResponseEntity.ok("Categories assigned");
    }

}
