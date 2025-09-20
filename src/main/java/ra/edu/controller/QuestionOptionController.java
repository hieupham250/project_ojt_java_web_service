package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.dto.request.QuestionOptionRequest;
import ra.edu.dto.response.BaseResponse;
import ra.edu.dto.response.PagedData;
import ra.edu.dto.response.QuestionOptionResponse;
import ra.edu.service.QuestionOptionService;

import java.time.LocalDateTime;

import static ra.edu.util.ResponseUtil.convertToPagedData;

@RestController
@RequestMapping("/api/question-options")
@RequiredArgsConstructor
public class QuestionOptionController {
    @Autowired
    private QuestionOptionService questionOptionService;

    @GetMapping
    public ResponseEntity<BaseResponse<PagedData<QuestionOptionResponse>>> getQuestionOptions(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "5") Integer size,
            @RequestParam(required = false) Integer questionId,
            @RequestParam(required = false) String search
    ) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<QuestionOptionResponse> questionOptions = questionOptionService.getQuestionOptions(questionId, search ,pageable);
        return ResponseEntity.ok(new BaseResponse<>(
                true,
                "Lấy danh sách câu trả lời thành công",
                convertToPagedData(questionOptions),
                null,
                LocalDateTime.now()
        ));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<QuestionOptionResponse>> create(@RequestBody @Valid QuestionOptionRequest request) {
        return new ResponseEntity<>(
                new BaseResponse<>(
                        true,
                        "Thêm câu trả lời thành công",
                        questionOptionService.create(request),
                        null,
                        LocalDateTime.now()
                ),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<QuestionOptionResponse>> update(@PathVariable Integer id, @RequestBody @Valid QuestionOptionRequest request) {
        return ResponseEntity.ok(
                new BaseResponse<>(
                        true,
                        "Cập nhật câu hỏi thành công",
                        questionOptionService.update(id, request),
                        null,
                        LocalDateTime.now()
                )
        );
    }

    @DeleteMapping("{id}")
    public ResponseEntity<BaseResponse<QuestionOptionResponse>> delete(@PathVariable Integer id) {
        return ResponseEntity.ok(new BaseResponse<>(
                true,
                "Xóa câu hỏi thành công",
                questionOptionService.delete(id),
                null,
                LocalDateTime.now()
        ));
    }
}
