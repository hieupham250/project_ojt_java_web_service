package ra.edu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExamSetResponse {
    private Integer id;
    private String title;
    private String description;
    private Integer duration;
    private Integer totalQuestions;
}
