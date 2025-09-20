package ra.edu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private Integer id;
    private String fullName;
    private String username;
    private String email;
    private String phone;
    private LocalDate dateOfBirth;
    private String roleName;
    private Boolean isVerify;
    private Boolean status;
}
