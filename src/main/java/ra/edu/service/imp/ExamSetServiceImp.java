package ra.edu.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.edu.dto.request.ExamSetRequest;
import ra.edu.dto.response.ExamSetResponse;
import ra.edu.entity.ExamSet;
import ra.edu.exception.ConflictException;
import ra.edu.exception.NotFoundException;
import ra.edu.mapper.ExamSetMapper;
import ra.edu.repository.ExamSetRepository;
import ra.edu.service.ExamSetService;

@Service
public class ExamSetServiceImp implements ExamSetService {
    @Autowired
    private ExamSetRepository examSetRepository;

    @Override
    public Page<ExamSetResponse> getExamSets(Pageable pageable, String search) {
        Page<ExamSet> examSets;
        if (search != null && !search.trim().isEmpty()) {
            examSets = examSetRepository.findByTitle(search, pageable);
        } else {
            examSets = examSetRepository.findByIsDeletedFalse(pageable);
        }
        return examSets.map(ExamSetMapper::toResponse);
    }

    @Override
    public ExamSetResponse create(ExamSetRequest request) {
        if (examSetRepository.existsByTitleIgnoreCaseAndIsDeletedFalse(request.getTitle())) {
            throw new ConflictException("Tiêu đề đề thi đã tồn tại");
        }

        ExamSet examSet = ExamSet.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .duration(request.getDuration())
                .totalQuestions(request.getTotalQuestions())
                .isDeleted(false)
                .build();
        examSetRepository.save(examSet);
        return ExamSetMapper.toResponse(examSet);
    }

    @Override
    public ExamSetResponse update(Integer id, ExamSetRequest request) {
        ExamSet examSet = examSetRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Không tồn tại đề thi"));

        boolean isTitleUpdated = !examSet.getTitle().equalsIgnoreCase(request.getTitle());

        if (isTitleUpdated && examSetRepository.existsByTitleIgnoreCaseAndIsDeletedFalse(request.getTitle())) {
            throw new ConflictException("Tiêu đề đề thi đã tồn tại");
        }

        examSet.setTitle(request.getTitle());
        examSet.setDescription(request.getDescription());
        examSet.setDuration(request.getDuration());
        examSet.setTotalQuestions(request.getTotalQuestions());
        examSet.setIsDeleted(false);
        examSetRepository.save(examSet);
        return ExamSetMapper.toResponse(examSet);
    }

    @Override
    public ExamSetResponse delete(Integer id) {
        ExamSet examSet = examSetRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Không tồn tại đề thi"));

        boolean hasQuestions = examSet.getQuestions().stream()
                .anyMatch(question -> !Boolean.TRUE.equals(question.getIsDeleted()));
        if (hasQuestions) {
            throw new ConflictException("Không thể xóa vì còn câu hỏi trong đề thi này");
        }
        examSet.setIsDeleted(true);
        examSetRepository.save(examSet);
        return ExamSetMapper.toResponse(examSet);
    }
}
