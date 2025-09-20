package ra.edu.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ra.edu.entity.QuestionOption;

import java.util.Optional;

public interface QuestionOptionRepository extends JpaRepository<QuestionOption, Integer> {
    Page<QuestionOption> findByIsDeletedFalse(Pageable pageable);

    @Query("SELECT qo FROM QuestionOption qo " +
            "WHERE qo.isDeleted = false " +
            "AND (:questionId IS NULL OR qo.question.id = :questionId) " +
            "AND (:keyword IS NULL OR qo.question.questionText LIKE %:keyword%)")
    Page<QuestionOption> findByQuestionIdAndQuestionText(
            @Param("questionId") Integer questionId,
            @Param("keyword") String keyword,
            Pageable pageable
    );

    boolean existsByQuestionIdAndOptionTextIgnoreCaseAndIsDeletedFalse(Integer questionId, String optionText);

    Optional<QuestionOption> findByIdAndIsDeletedFalse(Integer id);
}
