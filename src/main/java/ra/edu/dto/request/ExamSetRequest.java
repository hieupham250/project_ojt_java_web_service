package ra.edu.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExamSetRequest {
    @NotBlank(message = "Tiêu đề đề thi không được để trống")
    private String title;
    @NotBlank(message = "Mô tả không được để trống")
    private String description;
    @NotNull(message = "Thời gian không được để trống")
    @Min(value = 0, message = "Thời gian phải lớn hơn 0")
    private Integer duration;
    @NotNull(message = "Số câu không được để trống")
    @Min(value = 0, message = "Số câu phải lớn hơn 0")
    private Integer totalQuestions;
}
