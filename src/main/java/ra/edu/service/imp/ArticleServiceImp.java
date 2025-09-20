package ra.edu.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.edu.dto.request.ArticleRequest;
import ra.edu.dto.response.ArticleResponse;
import ra.edu.entity.Article;
import ra.edu.exception.ConflictException;
import ra.edu.exception.NotFoundException;
import ra.edu.mapper.ArticleMapper;
import ra.edu.repository.ArticleRepository;
import ra.edu.service.ArticleService;

import java.time.LocalDate;

@Service
public class ArticleServiceImp implements ArticleService {
    @Autowired
    ArticleRepository articleRepository;

    @Override
    public Page<ArticleResponse> getArticles(Pageable pageable, String search) {
        Page<Article> articles;
        if (search != null && !search.trim().isEmpty()) {
            articles = articleRepository.findByTitle(search, pageable);
        } else {
            articles = articleRepository.findByIsDeletedFalse(pageable);
        }
        return articles.map(ArticleMapper::toResponse);
     }

    @Override
    public ArticleResponse create(ArticleRequest request) {
        if (articleRepository.existsByTitleIgnoreCaseAndIsDeletedFalse(request.getTitle())) {
            throw new ConflictException("Tiêu đề bài viết đã tồn tại");
        }
        Article article = Article.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .thumbnail(request.getThumbnail())
                .isDeleted(false)
                .createdAt(LocalDate.now())
                .build();
        articleRepository.save(article);
        return ArticleMapper.toResponse(article);
    }

    @Override
    public ArticleResponse update(Integer id, ArticleRequest request) {
        Article article = articleRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Không tồn tại bài viết"));

        boolean isTitleUpdated =  !article.getTitle().equalsIgnoreCase(request.getTitle());
        if (isTitleUpdated && articleRepository.existsByTitleIgnoreCaseAndIsDeletedFalse(request.getTitle())) {
            throw new ConflictException("Tiêu đề bài viết đã tồn tại");
        }
        article.setTitle(request.getTitle());
        article.setContent(request.getContent());
        article.setThumbnail(request.getThumbnail());
        article.setIsDeleted(false);
        article.setUpdatedAt(LocalDate.now());
        articleRepository.save(article);
        return ArticleMapper.toResponse(article);
    }

    @Override
    public ArticleResponse delete(Integer id) {
        Article article = articleRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Không tồn tại bài viết"));

        article.setIsDeleted(true);
        articleRepository.save(article);
        return ArticleMapper.toResponse(article);
    }
}
