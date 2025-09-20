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
import ra.edu.dto.request.QuestionRequest;
import ra.edu.dto.response.BaseResponse;
import ra.edu.dto.response.PagedData;
import ra.edu.dto.response.QuestionResponse;
import ra.edu.service.QuestionService;

import java.time.LocalDateTime;

import static ra.edu.util.ResponseUtil.convertToPagedData;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @GetMapping
    public ResponseEntity<BaseResponse<PagedData<QuestionResponse>>> getQuestion(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "5") Integer size,
            @RequestParam(required = false) Integer examSetId,
            @RequestParam(required = false) String search

    ) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<QuestionResponse> questions = questionService.getQuestions(examSetId, search, pageable);

        return ResponseEntity.ok(new BaseResponse<>(
                true,
                "Lấy danh sách câu hỏi thành công",
                convertToPagedData(questions),
                null,
                LocalDateTime.now()
        ));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<QuestionResponse>> create(@RequestBody @Valid QuestionRequest request) {
        return new ResponseEntity<>(
                new BaseResponse<>(
                        true,
                        "Thêm câu hỏi thành công",
                        questionService.create(request),
                        null,
                        LocalDateTime.now()
                ),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<QuestionResponse>> update(@PathVariable Integer id, @RequestBody @Valid QuestionRequest request) {
        return ResponseEntity.ok(
                new BaseResponse<>(
                        true,
                        "Cập nhật câu hỏi thành công",
                        questionService.update(id, request),
                        null,
                        LocalDateTime.now()
                )
        );
    }

    @DeleteMapping("{id}")
    public ResponseEntity<BaseResponse<QuestionResponse>> delete(@PathVariable Integer id) {
        return ResponseEntity.ok(new BaseResponse<>(
                true,
                "Xóa câu hỏi thành công",
                questionService.delete(id),
                null,
                LocalDateTime.now()
        ));
    }
}
