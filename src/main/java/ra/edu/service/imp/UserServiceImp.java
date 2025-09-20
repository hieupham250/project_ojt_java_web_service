package ra.edu.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.edu.dto.response.UserResponse;
import ra.edu.entity.User;
import ra.edu.exception.NotFoundException;
import ra.edu.mapper.UserMapper;
import ra.edu.repository.UserRepository;
import ra.edu.service.UserService;

@Service
public class UserServiceImp implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public Page<UserResponse> getUsers(Pageable pageable, String search) {
        Page<User> usersPage;

        if (search == null || search.trim().isEmpty()) {
            usersPage = userRepository.findAllExcludeAdmin(pageable);
        } else {
            usersPage = userRepository.findByNameOrEmail(search.trim(), pageable);
        }

        return usersPage.map(UserMapper::toResponse);
    }

    @Override
    public UserResponse softDelete(Integer id) {
        User user = userRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Người dùng không tồn tại"));
        user.setIsDeleted(true);
        userRepository.save(user);

        return UserMapper.toResponse(user);
    }
}
