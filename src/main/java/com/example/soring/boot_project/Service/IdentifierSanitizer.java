package com.example.soring.boot_project.Service;

import org.springframework.stereotype.Component;

@Component

public class IdentifierSanitizer {
    public String sanitize(String value) {
        return value.toLowerCase()
                .replaceAll("[^a-z0-9_]", "_")
                .replaceAll("_+", "_");
    }
}
