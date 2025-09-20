package ra.edu.mapper;

import ra.edu.dto.response.ArticleResponse;
import ra.edu.entity.Article;

public class ArticleMapper {
    public static ArticleResponse toResponse(Article article) {
        if (article == null) return null;

        return new ArticleResponse(
                article.getId(),
                article.getTitle(),
                article.getContent(),
                article.getThumbnail(),
                article.getCreatedAt(),
                article.getUpdatedAt()
        );
    }
}
