package ra.edu.mapper;

import ra.edu.dto.response.ExamSetResponse;
import ra.edu.entity.ExamSet;

public class ExamSetMapper {
    public static ExamSetResponse toResponse(ExamSet examSet) {
        if (examSet == null) return null;

        return new ExamSetResponse(
                examSet.getId(),
                examSet.getTitle(),
                examSet.getDescription(),
                examSet.getDuration(),
                examSet.getTotalQuestions()
        );
    }
}
