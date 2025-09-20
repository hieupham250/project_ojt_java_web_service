package ra.edu.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.edu.dto.request.QuestionRequest;
import ra.edu.dto.response.QuestionResponse;
import ra.edu.entity.ExamSet;
import ra.edu.entity.Question;
import ra.edu.exception.ConflictException;
import ra.edu.exception.NotFoundException;
import ra.edu.mapper.QuestionMapper;
import ra.edu.repository.ExamSetRepository;
import ra.edu.repository.QuestionOptionRepository;
import ra.edu.repository.QuestionRepository;
import ra.edu.service.QuestionService;

@Service
public class QuestionServiceImp implements QuestionService {
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private ExamSetRepository examSetRepository;

    @Override
    public Page<QuestionResponse> getQuestions(Integer examSetId, String search, Pageable pageable) {
        Page<Question> questions;
        if (examSetId != null && examSetId > 0 || search != null && !search.trim().isEmpty()) {
            questions = questionRepository.findByQuestionTextAndExamSet(examSetId, search, pageable);
        } else {
            questions = questionRepository.findByIsDeletedFalse(pageable);
        }

        return questions.map(QuestionMapper::toResponse);
    }

    @Override
    public QuestionResponse create(QuestionRequest request) {
        if (questionRepository.existsActiveQuestionInExamSet(request.getExamSetId(), request.getQuestionText())) {
            throw new ConflictException("Câu hỏi đã tồn tại");
        }

        ExamSet examSet = examSetRepository.findByIdAndIsDeletedFalse(request.getExamSetId())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy đề thi với id: " + request.getExamSetId()));

        long activeQuestions = questionRepository.countByExamSetAndIsDeletedFalse(examSet);
        if (activeQuestions >= examSet.getTotalQuestions()) {
            throw new ConflictException("Không thể thêm câu hỏi, đã đạt tối đa: " + examSet.getTotalQuestions());
        }

        Question question = Question.builder()
                .examSet(examSet)
                .questionText(request.getQuestionText())
                .isDeleted(false)
                .build();

        questionRepository.save(question);
        return QuestionMapper.toResponse(question);
    }

    @Override
    public QuestionResponse update(Integer id, QuestionRequest request) {
        Question question = questionRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Không tồn tại câu hỏi"));

        boolean isQuestionUpdated = !question.getQuestionText().equalsIgnoreCase(request.getQuestionText());
        if (isQuestionUpdated && questionRepository.existsActiveQuestionInExamSet(request.getExamSetId(), request.getQuestionText())) {
            throw new ConflictException("Câu hỏi đã tồn tại");
        }

        ExamSet examSet = examSetRepository.findByIdAndIsDeletedFalse(request.getExamSetId())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy đề thi với id: " + request.getExamSetId()));

        question.setExamSet(examSet);
        question.setQuestionText(request.getQuestionText());
        question.setIsDeleted(false);

        questionRepository.save(question);
        return QuestionMapper.toResponse(question);
    }

    @Override
    public QuestionResponse delete(Integer id) {
        Question question = questionRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Không tồn tại câu hỏi"));

        boolean hasQuestionOption = question.getOptions().stream()
                .anyMatch(questionOption -> !Boolean.TRUE.equals(questionOption.getIsDeleted()));

        if (hasQuestionOption) {
            throw new ConflictException("Không thể xóa vì còn đáp án trong câu hỏi này");
        }
        question.setIsDeleted(true);
        questionRepository.save(question);
        return QuestionMapper.toResponse(question);
    }
}
