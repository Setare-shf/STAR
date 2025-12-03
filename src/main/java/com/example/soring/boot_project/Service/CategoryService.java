package com.example.soring.boot_project.Service;
import com.example.soring.boot_project.model.Category;
import com.example.soring.boot_project.repository.CategoryRepository;
import com.example.soring.boot_project.Util.SqlUtils;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final JdbcTemplate jdbcTemplate;

    public CategoryService(CategoryRepository categoryRepository, JdbcTemplate jdbcTemplate) {
        this.categoryRepository = categoryRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public Category createCategory(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name required");
        }
        String slug = name.trim().toLowerCase().replaceAll("[^a-z0-9]+", "_");
        String tableName = "news_" + slug;
        if (!SqlUtils.isValidTableName(tableName)) {
            throw new IllegalArgumentException("Invalid category name resulted in invalid tableName: " + tableName);
        }
        if (categoryRepository.findByName(name).isPresent()) {
            throw new IllegalArgumentException("Category already exists");
        }

        Category c = Category.builder().name(name).tableName(tableName).build();
        Category saved = categoryRepository.save(c);

        // Create table (fields optional)
        String quoted = SqlUtils.quoteIdentifier(tableName);
        String sql = "CREATE TABLE IF NOT EXISTS " + quoted + " ("
                + "id SERIAL PRIMARY KEY, "
                + "title TEXT, "
                + "summary TEXT, "
                + "content TEXT, "
                + "gallery TEXT, "     // can store JSON stringified list of URLs
                + "video_url TEXT, "
                + "status VARCHAR(20), " // draft/published
                + "created_at TIMESTAMP DEFAULT NOW(), "
                + "updated_at TIMESTAMP, "
                + "reporter_id BIGINT"
                + ");";
        jdbcTemplate.execute(sql);
        return saved;
    }

    @Transactional
    public void deleteCategory(Long id) {
        Category c = categoryRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Category not found"));
        String tableName = c.getTableName();
        if (!SqlUtils.isValidTableName(tableName)) {
            throw new IllegalStateException("Invalid table name stored");
        }
        String sql = "DROP TABLE IF EXISTS " + SqlUtils.quoteIdentifier(tableName) + " CASCADE;";
        jdbcTemplate.execute(sql);
        categoryRepository.delete(c);
    }
}

