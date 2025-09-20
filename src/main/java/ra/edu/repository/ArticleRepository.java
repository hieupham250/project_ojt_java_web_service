package ra.edu.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ra.edu.entity.Article;

import java.util.Optional;

public interface ArticleRepository extends JpaRepository<Article, Integer> {
    Page<Article> findByIsDeletedFalse(Pageable pageable);

    @Query("SELECT a FROM Article a WHERE a.isDeleted = false AND LOWER(a.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Article> findByTitle(@Param("keyword") String keyword, Pageable pageable);

    boolean existsByTitleIgnoreCaseAndIsDeletedFalse(String title);
    Optional<Article> findByIdAndIsDeletedFalse(Integer id);
}
