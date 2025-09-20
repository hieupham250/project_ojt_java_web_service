package ra.edu.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.edu.dto.request.QuestionOptionRequest;
import ra.edu.dto.response.QuestionOptionResponse;
import ra.edu.entity.Question;
import ra.edu.entity.QuestionOption;
import ra.edu.exception.ConflictException;
import ra.edu.exception.NotFoundException;
import ra.edu.mapper.QuestionOptionMapper;
import ra.edu.repository.QuestionOptionRepository;
import ra.edu.repository.QuestionRepository;
import ra.edu.service.QuestionOptionService;

@Service
public class QuestionOptionServiceImp implements QuestionOptionService {
    @Autowired
    private QuestionOptionRepository questionOptionRepository;
    @Autowired
    private QuestionRepository questionRepository;

    @Override
    public Page<QuestionOptionResponse> getQuestionOptions(Integer questionId, String search, Pageable pageable) {
        Page<QuestionOption> questionOptions;
        if (questionId != null && questionId > 0 || search != null && !search.trim().isEmpty()) {
            questionOptions = questionOptionRepository.findByQuestionIdAndQuestionText(questionId, search, pageable);
        } else {
            questionOptions = questionOptionRepository.findByIsDeletedFalse(pageable);
        }
        return questionOptions.map(QuestionOptionMapper::toResponse);
    }

    @Override
    public QuestionOptionResponse create(QuestionOptionRequest request) {
        if (questionOptionRepository.existsByQuestionIdAndOptionTextIgnoreCaseAndIsDeletedFalse(request.getQuestionId(), request.getOptionText())) {
            throw new ConflictException("Câu trả lời cho câu hỏi đã tồn tại");
        }

        Question question = questionRepository.findByIdAndIsDeletedFalse(request.getQuestionId())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy câu hỏi với id: " + request.getQuestionId()));

        QuestionOption questionOption = QuestionOption.builder()
                .question(question)
                .optionText(request.getOptionText())
                .isCorrect(request.getIsCorrect())
                .isDeleted(false)
                .build();

        questionOptionRepository.save(questionOption);
        return QuestionOptionMapper.toResponse(questionOption);
    }

    @Override
    public QuestionOptionResponse update(Integer id, QuestionOptionRequest request) {
        QuestionOption questionOption = questionOptionRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Không tồn tại câu trả lời"));

        boolean isOptionTextUpdated = !questionOption.getOptionText().equalsIgnoreCase(request.getOptionText());
        if (isOptionTextUpdated && questionOptionRepository.existsByQuestionIdAndOptionTextIgnoreCaseAndIsDeletedFalse(request.getQuestionId(), request.getOptionText())) {
            throw new ConflictException("Câu trả lời cho câu hỏi đã tồn tại");
        }

        Question question = questionRepository.findByIdAndIsDeletedFalse(request.getQuestionId())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy câu hỏi với id: " + request.getQuestionId()));

        questionOption.setQuestion(question);
        questionOption.setOptionText(request.getOptionText());
        questionOption.setCorrect(request.getIsCorrect());
        questionOption.setIsDeleted(false);

        questionOptionRepository.save(questionOption);
        return QuestionOptionMapper.toResponse(questionOption);
    }

    @Override
    public QuestionOptionResponse delete(Integer id) {
        QuestionOption questionOption = questionOptionRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Không tồn tại câu trả lời"));

        questionOption.setIsDeleted(true);
        questionOptionRepository.save(questionOption);
        return QuestionOptionMapper.toResponse(questionOption);
    }
}
