package ra.edu.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ra.edu.entity.ExamSet;

import java.util.Optional;

public interface ExamSetRepository extends JpaRepository<ExamSet, Integer> {
    Page<ExamSet> findByIsDeletedFalse(Pageable pageable);

    @Query("SELECT e FROM ExamSet e WHERE e.isDeleted = false AND LOWER(e.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<ExamSet> findByTitle(@Param("keyword") String keyword, Pageable pageable);

    boolean existsByTitleIgnoreCaseAndIsDeletedFalse(String title);
    Optional<ExamSet> findByIdAndIsDeletedFalse(Integer id);
}
