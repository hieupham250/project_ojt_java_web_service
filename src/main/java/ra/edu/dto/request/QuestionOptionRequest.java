package ra.edu.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionOptionRequest {
    @NotNull(message = "Mã câu hỏi không được để trống")
    private Integer questionId;
    @NotBlank(message = "Câu trả lời không được để trống")
    private String optionText;
    @NotNull(message = "Phải chọn true/false cho câu trả lời")
    private Boolean isCorrect;
}
