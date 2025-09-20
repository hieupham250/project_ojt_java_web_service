package ra.edu.mapper;

import ra.edu.dto.response.QuestionResponse;
import ra.edu.entity.Question;

public class QuestionMapper {
    public static QuestionResponse toResponse(Question question) {
        if (question == null) return null;

        return new QuestionResponse(
                question.getId(),
                question.getExamSet().getTitle(),
                question.getQuestionText()
        );
    }
}
