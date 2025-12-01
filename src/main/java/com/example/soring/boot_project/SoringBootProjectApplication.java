package com.example.soring.boot_project;

import com.example.soring.boot_project.model.Role;
import com.example.soring.boot_project.model.User;
import com.example.soring.boot_project.repository.RoleRepository;
import com.example.soring.boot_project.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

import static java.util.Set.of;

@SpringBootApplication
public class SoringBootProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(SoringBootProjectApplication.class, args);
    }
    @Bean
    CommandLineRunner run(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            // اگر نقشی وجود ندارد، اضافه می‌کنیم
            Role superAdminRole = roleRepo.findByName("ROLE_SUPER_ADMIN");
            if (superAdminRole == null) {
                superAdminRole = roleRepo.save(new Role(null, "ROLE_SUPER_ADMIN"));
                roleRepo.save(new Role(null, "ROLE_ADMIN"));
                roleRepo.save(new Role(null, "ROLE_REPORTER"));
            }

            // اگر کاربر سوپرادمین وجود ندارد، ایجادش می‌کنیم
            if (userRepo.findByUsername("superadmin").isEmpty()) {
                User user = new User();
                user.setUsername("superadmin");
                user.setPassword(encoder.encode("12345")); // رمز: 12345
                user.setRoles(Set.of(superAdminRole));
                userRepo.save(user);
                System.out.println(" SUPER_ADMIN User created -> username: superadmin | password: 12345");
            }
        };
    }
    }

