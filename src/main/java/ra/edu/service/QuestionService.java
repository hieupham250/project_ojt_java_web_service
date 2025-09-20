package ra.edu.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.edu.dto.request.QuestionRequest;
import ra.edu.dto.response.QuestionResponse;

public interface QuestionService {
    Page<QuestionResponse> getQuestions(Integer examSetId, String search, Pageable pageable);
    QuestionResponse create(QuestionRequest request);
    QuestionResponse update(Integer id, QuestionRequest request);
    QuestionResponse delete(Integer id);
}
