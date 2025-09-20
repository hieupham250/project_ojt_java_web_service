package ra.edu.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.edu.dto.request.ArticleRequest;
import ra.edu.dto.response.ArticleResponse;
import ra.edu.entity.Article;

public interface ArticleService {
    Page<ArticleResponse> getArticles(Pageable pageable, String search);
    ArticleResponse create(ArticleRequest request);
    ArticleResponse update(Integer id, ArticleRequest request);
    ArticleResponse delete(Integer id);
}
