package ra.edu.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionRequest {
    @NotNull(message = "Mã đề thi không được để trống")
    private Integer examSetId;
    @NotBlank(message = "Câu hỏi không được để trống")
    private String questionText;
}
