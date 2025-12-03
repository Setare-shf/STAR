package com.example.soring.boot_project.contoroller;
import com.example.soring.boot_project.Service.NewsService;
import com.example.soring.boot_project.model.Category;
import com.example.soring.boot_project.repository.CategoryRepository;
import com.example.soring.boot_project.repository.ReporterCategoryAccessRepository;
import com.example.soring.boot_project.Service.NewsService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/reporter")
public class ReporterController {

    private final ReporterCategoryAccessRepository accessRepository;
    private final CategoryRepository categoryRepository;
    private final NewsService newsService;

    public ReporterController(ReporterCategoryAccessRepository accessRepository,
                              CategoryRepository categoryRepository,
                              NewsService newsService) {
        this.accessRepository = accessRepository;
        this.categoryRepository = categoryRepository;
        this.newsService = newsService;
    }

    private void assertAccess(Long reporterId, Long categoryId) {
        if (!accessRepository.existsByReporterIdAndCategoryId(reporterId, categoryId)) {
            throw new SecurityException("no access to category");
        }
    }

    // create news
    @PostMapping("/category/{categoryId}/news")
    public ResponseEntity<?> createNews(@PathVariable Long categoryId, @RequestBody Map<String,Object> payload, Authentication auth) {
        // we expect payload: title, summary, content, gallery, videoUrl, reporterId (or infer from auth)
        Long reporterId = payload.get("reporterId") != null ? Long.valueOf(payload.get("reporterId").toString()) : null;
        if (reporterId == null) throw new IllegalArgumentException("reporterId required in payload");
        assertAccess(reporterId, categoryId);
        Category c = categoryRepository.findById(categoryId).orElseThrow(() -> new IllegalArgumentException("cat not found"));
        Map<String,Object> created = newsService.createNews(c.getTableName(), reporterId,
                (String)payload.get("title"),
                (String)payload.get("summary"),
                (String)payload.get("content"),
                payload.get("gallery") != null ? payload.get("gallery").toString() : null,
                payload.get("videoUrl") != null ? payload.get("videoUrl").toString() : null,
                payload.get("status") != null ? payload.get("status").toString() : "draft"
        );
        return ResponseEntity.ok(created);
    }

    @PutMapping("/category/{categoryId}/news/{id}")
    public ResponseEntity<?> updateNews(@PathVariable Long categoryId, @PathVariable Long id, @RequestBody Map<String,Object> payload) {
        Long reporterId = payload.get("reporterId") != null ? Long.valueOf(payload.get("reporterId").toString()) : null;
        if (reporterId == null) throw new IllegalArgumentException("reporterId required in payload");
        assertAccess(reporterId, categoryId);
        Category c = categoryRepository.findById(categoryId).orElseThrow(() -> new IllegalArgumentException("cat not found"));

        // allowed update fields only (whitelist)
        Map<String,Object> updates = new LinkedHashMap<>();
        if (payload.containsKey("title")) updates.put("title", payload.get("title"));
        if (payload.containsKey("summary")) updates.put("summary", payload.get("summary"));
        if (payload.containsKey("content")) updates.put("content", payload.get("content"));
        if (payload.containsKey("gallery")) updates.put("gallery", payload.get("gallery"));
        if (payload.containsKey("videoUrl")) updates.put("video_url", payload.get("videoUrl"));
        if (payload.containsKey("status")) updates.put("status", payload.get("status"));

        int updated = newsService.updateNews(c.getTableName(), id, reporterId, updates, true);
        return ResponseEntity.ok(Map.of("updated", updated));
    }

    // delete news
    @DeleteMapping("/category/{categoryId}/news/{id}")
    public ResponseEntity<?> deleteNews(@PathVariable Long categoryId, @PathVariable Long id, @RequestParam Long reporterId) {
        assertAccess(reporterId, categoryId);
        Category c = categoryRepository.findById(categoryId).orElseThrow(() -> new IllegalArgumentException("cat not found"));
        int deleted = newsService.deleteNews(c.getTableName(), id, reporterId, true);
        return ResponseEntity.ok(Map.of("deleted", deleted));
    }


    @GetMapping("/category/{categoryId}/news")
    public ResponseEntity<?> listNews(@PathVariable Long categoryId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        Category c = categoryRepository.findById(categoryId).orElseThrow(() -> new IllegalArgumentException("cat not found"));
        List<Map<String,Object>> list = newsService.listNews(c.getTableName(), size, page * size);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/category/{categoryId}/news/{id}")
    public ResponseEntity<?> getNews(@PathVariable Long categoryId, @PathVariable Long id) {
        Category c = categoryRepository.findById(categoryId).orElseThrow(() -> new IllegalArgumentException("cat not found"));
        Map<String,Object> item = newsService.getNewsById(c.getTableName(), id);
        return ResponseEntity.ok(item);
    }
}

