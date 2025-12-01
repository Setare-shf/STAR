package Service;



import com.example.soring.boot_project.model.News;
import com.example.soring.boot_project.repository.NewsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NewsService {

    private final NewsRepository newsRepository;

    public News save(News news){
        return newsRepository.save(news);
    }
}

