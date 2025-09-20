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
import ra.edu.dto.request.BannerRequest;
import ra.edu.dto.response.BannerResponse;
import ra.edu.dto.response.BaseResponse;
import ra.edu.dto.response.PagedData;
import ra.edu.service.BannerService;

import java.time.LocalDateTime;

import static ra.edu.util.ResponseUtil.convertToPagedData;

@RestController
@RequestMapping("/api/banners")
@RequiredArgsConstructor
public class BannerController {
    @Autowired
    BannerService bannerService;

    @GetMapping
    public ResponseEntity<BaseResponse<PagedData<BannerResponse>>> getBanner(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "5") Integer size
    ) {
     Pageable pageable = PageRequest.of(page - 1, size);
     Page<BannerResponse> banners = bannerService.getBanners(pageable);
     return ResponseEntity.ok(new BaseResponse<>(
             true,
             "Lấy danh sách banner thành công",
             convertToPagedData(banners),
             null,
             LocalDateTime.now()
     ));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<BannerResponse>> createBanner(@RequestBody @Valid BannerRequest request) {
        return new ResponseEntity<>(
                new BaseResponse<>(
                        true,
                        "Thêm banner thành công",
                        bannerService.create(request),
                        null,
                        LocalDateTime.now()
                ),
                HttpStatus.CREATED
        );
    }

    @DeleteMapping("{id}")
    public ResponseEntity<BaseResponse<BannerResponse>> deleteBanner(@PathVariable Integer id) {
        return ResponseEntity.ok(new BaseResponse<>(
                true,
                "Xóa sản phẩm thành công",
                bannerService.delete(id),
                null,
                LocalDateTime.now()
        ));
    }
}
