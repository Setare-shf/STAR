package com.example.soring.boot_project.contoroller;
import com.example.soring.boot_project.Config.JWTUtility;
import com.example.soring.boot_project.model.Role;
import com.example.soring.boot_project.model.User;
import com.example.soring.boot_project.repository.RoleRepository;
import com.example.soring.boot_project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Set;
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JWTUtility jwtUtility;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );

            UserDetails userDetails = (UserDetails) auth.getPrincipal();
            String token = jwtUtility.generateToken(userDetails.getUsername());

            return ResponseEntity.ok(Map.of("token", token, "username", userDetails.getUsername(), "roles", userDetails.getAuthorities()));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body("Invalid credentials");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Auth error: " + e.getMessage());
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (userRepository.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }

        User u = new User();
        u.setUsername(req.getUsername());
        u.setPassword(passwordEncoder.encode(req.getPassword()));

        String roleName = (req.getRole() == null || req.getRole().isBlank()) ? "ROLE_REPORTER" : req.getRole().toUpperCase();
        // if user passed "SUPER_ADMIN" convert to ROLE_SUPER_ADMIN etc.
        if (!roleName.startsWith("ROLE_")) roleName = "ROLE_" + roleName;

        Role role = roleRepository.findByName(roleName);
        if (role == null) {
            role = Role.builder().name(roleName).build();
            roleRepository.save(role);
        }

        u.setRoles(Set.of(role));
        User saved = userRepository.save(u);
        return ResponseEntity.ok(Map.of("id", saved.getId(), "username", saved.getUsername()));
    }

    // DTOs
    public static class LoginRequest {
        private String username;
        private String password;
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class RegisterRequest {
        private String username;
        private String password;
        private String role; // optional: SUPER_ADMIN, ADMIN, REPORTER or ROLE_SUPER_ADMIN
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }
}
