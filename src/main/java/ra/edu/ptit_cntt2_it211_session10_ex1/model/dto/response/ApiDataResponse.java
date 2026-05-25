package ra.edu.ptit_cntt2_it211_session10_ex1.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiDataResponse<T> {
    private Boolean sucssess;
    private String message;
    private T data;
    private HttpStatus httpStatus;
}
