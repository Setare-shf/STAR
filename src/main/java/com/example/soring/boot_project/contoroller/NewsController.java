package com.example.soring.boot_project.contoroller;

import com.example.soring.boot_project.model.News;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    @PostMapping("/category/{categoryId}")
    public News createNews(@PathVariable Long categoryId, @RequestBody News news) {
        return newsService.createNews(categoryId, news);
    }

    @PutMapping("/{id}")
    public News updateNews(@PathVariable Long id, @RequestBody News news) {
        return newsService.updateNews(id, news);
    }

    @GetMapping("/category/{categoryId}")
    public List<News> getByCategory(@PathVariable Long categoryId) {
        return newsService.getByCategory(categoryId);
    }
}


