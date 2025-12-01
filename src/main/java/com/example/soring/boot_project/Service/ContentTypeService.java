package com.example.soring.boot_project.Service;

import com.example.soring.boot_project.Dto.CreateContentTypeDto;
import com.example.soring.boot_project.model.ContentType;
import com.example.soring.boot_project.repository.ContentTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContentTypeService {

    private final ContentTypeRepository contentTypeRepo;
    private final IdentifierSanitizer sanitizer;  // برای sanitize کردن نام‌ها

    public ContentType create(CreateContentTypeDto dto) {
        // TODO: validate dto
        // TODO: تولید نام امن جدول
        // TODO: تبدیل فیلدها به JSON
        // TODO: ذخیره در دیتابیس
        return null;
    }

    public ContentType get(Long id) {
        return contentTypeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    public List<ContentType> listByReporter(Long reporterId) {
        return contentTypeRepo.findByReporterId(reporterId);
    }

    public ContentType approve(Long id, String approverUsername) {
        // TODO: بررسی نقش ADMIN
        // TODO: تغییر استاتوس قالب
        return null;
    }
}
