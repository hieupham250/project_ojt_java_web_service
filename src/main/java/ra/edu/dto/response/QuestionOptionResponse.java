package ra.edu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionOptionResponse {
    private Integer id;
    private String questionText;
    private String optionText;
    private boolean isCorrect;
}
