package ra.edu.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "exam_sets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExamSet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(unique = true, nullable = false)
    private String title;
    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;
    @Column(nullable = false)
    private Integer duration;
    @Column(name = "total_questions", nullable = false)
    private Integer totalQuestions;
    private Boolean isDeleted = false;
    @OneToMany(mappedBy = "examSet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Question> questions;
}
