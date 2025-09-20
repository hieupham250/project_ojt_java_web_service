package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ra.edu.dto.response.BaseResponse;
import ra.edu.dto.response.PagedData;
import ra.edu.dto.response.UserResponse;
import ra.edu.service.UserService;

import java.time.LocalDateTime;

import static ra.edu.util.ResponseUtil.convertToPagedData;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<BaseResponse<PagedData<UserResponse>>> getUsers(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "5") Integer size,
            @RequestParam(required = false) String search
    ) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<UserResponse> users = userService.getUsers(pageable, search);
        return ResponseEntity.ok(new BaseResponse<>(
                true,
                "Lấy danh sách người dùng thành công",
                convertToPagedData(users),
                null,
                LocalDateTime.now()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<UserResponse>> softDeleteUser(@PathVariable Integer id) {
        UserResponse deletedUser = userService.softDelete(id);
        return ResponseEntity.ok(new BaseResponse<>(
                true,
                "Xóa người dùng thành công",
                deletedUser,
                null,
                LocalDateTime.now()));
    }
}
