package ra.edu.mapper;

import ra.edu.dto.response.QuestionOptionResponse;
import ra.edu.entity.QuestionOption;

public class QuestionOptionMapper {
    public static QuestionOptionResponse toResponse(QuestionOption questionOption) {
        if (questionOption == null) return null;

        return new QuestionOptionResponse(
                questionOption.getId(),
                questionOption.getQuestion().getQuestionText(),
                questionOption.getOptionText(),
                questionOption.isCorrect()
        );
    }
}
