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
import ra.edu.dto.request.ExamSetRequest;
import ra.edu.dto.response.BaseResponse;
import ra.edu.dto.response.ExamSetResponse;
import ra.edu.dto.response.PagedData;
import ra.edu.service.ExamSetService;

import java.time.LocalDateTime;

import static ra.edu.util.ResponseUtil.convertToPagedData;

@RestController
@RequestMapping("/api/exam-sets")
@RequiredArgsConstructor
public class ExamSetController {
    @Autowired
    private ExamSetService examSetService;

    @GetMapping
    public ResponseEntity<BaseResponse<PagedData<ExamSetResponse>>> getExamSets(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "5") Integer size,
            @RequestParam(required = false) String search
    ) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<ExamSetResponse> examSets = examSetService.getExamSets(pageable, search);
        return ResponseEntity.ok(new BaseResponse<>(
                true,
                "Lấy danh sách đề thi thành công",
                convertToPagedData(examSets),
                null,
                LocalDateTime.now()
        ));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<ExamSetResponse>> create(@RequestBody @Valid ExamSetRequest request) {
        return new ResponseEntity<>(
                new BaseResponse<>(
                        true,
                        "Thêm đề thi thành công",
                        examSetService.create(request),
                        null,
                        LocalDateTime.now()
                ),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<ExamSetResponse>> update(@PathVariable Integer id, @RequestBody @Valid ExamSetRequest request) {
        return ResponseEntity.ok(
                new BaseResponse<>(
                        true,
                        "Cập nhật đề thi thành công",
                        examSetService.update(id, request),
                        null,
                        LocalDateTime.now()
                )
        );
    }

    @DeleteMapping("{id}")
    public ResponseEntity<BaseResponse<ExamSetResponse>> delete(@PathVariable Integer id) {
        return ResponseEntity.ok(new BaseResponse<>(
                true,
                "Xóa đề thi thành công",
                examSetService.delete(id),
                null,
                LocalDateTime.now()
        ));
    }
}
