package ra.edu.service;

import ra.edu.dto.request.UserLogin;
import ra.edu.dto.response.JWTResponse;

public interface AuthService {
    JWTResponse login(UserLogin userLogin);
}
