package ra.edu.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticleResponse {
    private Integer id;
    private String title;
    private String content;
    private String thumbnail;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
