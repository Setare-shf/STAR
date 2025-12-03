package com.example.soring.boot_project.Service;
import com.example.soring.boot_project.repository.CategoryRepository;
import com.example.soring.boot_project.Util.SqlUtils;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class NewsService {

    private final JdbcTemplate jdbcTemplate;
    private final CategoryRepository categoryRepository;

    public NewsService(JdbcTemplate jdbcTemplate, CategoryRepository categoryRepository) {
        this.jdbcTemplate = jdbcTemplate;
        this.categoryRepository = categoryRepository;
    }

    private void validateTableName(String tableName) {
        if (!SqlUtils.isValidTableName(tableName)) throw new IllegalArgumentException("Invalid table name");
    }

    @Transactional
    public Map<String,Object> createNews(String tableName, Long reporterId, String title, String summary, String content, String gallery, String videoUrl, String status) {
        validateTableName(tableName);
        String quoted = SqlUtils.quoteIdentifier(tableName);
        String sql = "INSERT INTO " + quoted + " (title, summary, content, gallery, video_url, status, reporter_id, updated_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, NOW()) RETURNING id, created_at;";
        Map<String,Object> result = jdbcTemplate.queryForMap(sql, title, summary, content, gallery, videoUrl, status, reporterId);
        return result;
    }

    @Transactional
    public int updateNews(String tableName, Long id, Long reporterId, Map<String,Object> updates, boolean restrictToReporter) {
        validateTableName(tableName);
        if (updates == null || updates.isEmpty()) return 0;
        String quoted = SqlUtils.quoteIdentifier(tableName);
        StringBuilder sb = new StringBuilder("UPDATE ").append(quoted).append(" SET ");
        List<Object> params = new ArrayList<>();
        boolean first = true;
        for (Map.Entry<String,Object> e : updates.entrySet()) {
            if (!first) sb.append(", ");
            sb.append(e.getKey()).append(" = ?");
            params.add(e.getValue());
            first = false;
        }
        sb.append(", updated_at = NOW()");
        if (restrictToReporter) {
            sb.append(" WHERE id = ? AND reporter_id = ?");
            params.add(id);
            params.add(reporterId);
        } else {
            sb.append(" WHERE id = ?");
            params.add(id);
        }
        return jdbcTemplate.update(sb.toString(), params.toArray());
    }

    @Transactional
    public int deleteNews(String tableName, Long id, Long reporterId, boolean restrictToReporter) {
        validateTableName(tableName);
        String quoted = SqlUtils.quoteIdentifier(tableName);
        String sql;
        if (restrictToReporter) {
            sql = "DELETE FROM " + quoted + " WHERE id = ? AND reporter_id = ?";
            return jdbcTemplate.update(sql, id, reporterId);
        } else {
            sql = "DELETE FROM " + quoted + " WHERE id = ?";
            return jdbcTemplate.update(sql, id);
        }
    }

    public List<Map<String,Object>> listNews(String tableName, int limit, int offset) {
        validateTableName(tableName);
        String quoted = SqlUtils.quoteIdentifier(tableName);
        String sql = "SELECT * FROM " + quoted + " ORDER BY created_at DESC LIMIT ? OFFSET ?";
        return jdbcTemplate.queryForList(sql, limit, offset);
    }

    public Map<String,Object> getNewsById(String tableName, Long id) {
        validateTableName(tableName);
        String quoted = SqlUtils.quoteIdentifier(tableName);
        String sql = "SELECT * FROM " + quoted + " WHERE id = ?";
        return jdbcTemplate.queryForMap(sql, id);
    }
}

