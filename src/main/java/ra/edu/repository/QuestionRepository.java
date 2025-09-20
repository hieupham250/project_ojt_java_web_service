package ra.edu.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ra.edu.entity.ExamSet;
import ra.edu.entity.Question;

import java.util.Optional;

public interface QuestionRepository extends JpaRepository<Question, Integer> {
    Page<Question> findByIsDeletedFalse(Pageable pageable);

    @Query("SELECT q FROM Question q " +
            "WHERE q.examSet.id = :examSetId " +
            "AND q.isDeleted = false " +
            "AND (:keyword IS NULL OR q.questionText LIKE %:keyword%)")
    Page<Question> findByQuestionTextAndExamSet(
            @Param("examSetId") Integer examSetId,
            @Param("keyword") String keyword,
            Pageable pageable
    );

    @Query("SELECT CASE WHEN COUNT(q) > 0 THEN true ELSE false END " +
            "FROM Question q " +
            "WHERE q.examSet.id = :examSetId " +
            "AND q.examSet.isDeleted = false " +
            "AND LOWER(q.questionText) = LOWER(:questionText)")
    boolean existsActiveQuestionInExamSet(
            @Param("examSetId") Integer examSetId,
            @Param("questionText") String questionText
    );

    long countByExamSetAndIsDeletedFalse(ExamSet examSet);

    Optional<Question> findByIdAndIsDeletedFalse(Integer id);
}
