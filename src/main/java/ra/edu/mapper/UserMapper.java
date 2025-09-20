package ra.edu.mapper;

import ra.edu.dto.response.UserResponse;
import ra.edu.entity.User;

public class UserMapper {
    public static UserResponse toResponse(User user) {
        if (user == null) return null;

        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getUsername(),
                user.getEmail(),
                user.getPhone(),
                user.getDateOfBirth(),
                user.getRole() != null ? user.getRole().getName().name() : null,
                user.getVerified(),
                user.getStatus()
        );
    }
}
