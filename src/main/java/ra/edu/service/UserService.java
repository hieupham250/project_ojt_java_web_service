package ra.edu.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ra.edu.dto.response.UserResponse;

public interface UserService {
    Page<UserResponse> getUsers(Pageable pageable, String search);
    UserResponse softDelete(Integer id);
}
