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
import ra.edu.dto.request.ArticleRequest;
import ra.edu.dto.response.ArticleResponse;
import ra.edu.dto.response.BaseResponse;
import ra.edu.dto.response.PagedData;
import ra.edu.service.ArticleService;

import java.time.LocalDateTime;

import static ra.edu.util.ResponseUtil.convertToPagedData;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    @GetMapping
    public ResponseEntity<BaseResponse<PagedData<ArticleResponse>>> getArticles(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "5") Integer size,
            @RequestParam(required = false) String search
    ) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<ArticleResponse> articles = articleService.getArticles(pageable, search);
        return ResponseEntity.ok(new BaseResponse<>(
                true,
                "Lấy danh sách bài viết thành công",
                convertToPagedData(articles),
                null,
                LocalDateTime.now()
        ));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<ArticleResponse>> create(@RequestBody @Valid ArticleRequest request) {
        return new ResponseEntity<>(
                new BaseResponse<>(
                        true,
                        "Thêm bài viết thành công",
                        articleService.create(request),
                        null,
                        LocalDateTime.now()
                ),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<ArticleResponse>> update(@PathVariable Integer id, @RequestBody @Valid ArticleRequest request) {
        return ResponseEntity.ok(
                new BaseResponse<>(
                        true,
                        "Cập nhật bài viết thành công",
                        articleService.update(id, request),
                        null,
                        LocalDateTime.now()
                )
        );
    }

    @DeleteMapping("{id}")
    public ResponseEntity<BaseResponse<ArticleResponse>> delete(@PathVariable Integer id) {
        return ResponseEntity.ok(new BaseResponse<>(
                true,
                "Xóa bài viết thành công",
                articleService.delete(id),
                null,
                LocalDateTime.now()
        ));
    }
}
