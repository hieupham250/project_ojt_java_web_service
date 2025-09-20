package ra.edu.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.edu.dto.request.QuestionOptionRequest;
import ra.edu.dto.response.QuestionOptionResponse;

public interface QuestionOptionService {
    Page<QuestionOptionResponse> getQuestionOptions(Integer questionId, String search, Pageable pageable);
    QuestionOptionResponse create(QuestionOptionRequest request);
    QuestionOptionResponse update(Integer id, QuestionOptionRequest request);
    QuestionOptionResponse delete(Integer id);
}
