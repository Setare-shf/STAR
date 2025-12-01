package com.example.soring.boot_project.contoroller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @GetMapping("/all")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public String allAdmins() {
        return " فقط سوپر ادمین به این دسترسی دارد!";
    }

    @PostMapping("/add")
    @PreAuthorize("hasAuthority('ROLE_SUPER_ADMIN')")
    public String addAdmin() {
        return "ادمین جدید اضافه شد.";
    }
}

