package ra.edu.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.edu.dto.request.ExamSetRequest;
import ra.edu.dto.response.ExamSetResponse;

public interface ExamSetService {
    Page<ExamSetResponse> getExamSets(Pageable pageable, String search);
    ExamSetResponse create(ExamSetRequest request);
    ExamSetResponse update(Integer id, ExamSetRequest request);
    ExamSetResponse delete(Integer id);
}
