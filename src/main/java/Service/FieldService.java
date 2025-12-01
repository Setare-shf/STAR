package Service;




import com.example.soring.boot_project.model.CustomField;
import com.example.soring.boot_project.repository.CategoryRepository;
import com.example.soring.boot_project.repository.CustomFieldRepository;
import com.example.soring.boot_project.model.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FieldService {

    private final CustomFieldRepository customFieldRepository;
    private final CategoryRepository categoryRepository;

    public CustomField createField(Long categoryId, CustomField field) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        field.setCategory(category);
        return customFieldRepository.save(field);
    }

    public void deleteField(Long id) {
        customFieldRepository.deleteById(id);
    }
}

