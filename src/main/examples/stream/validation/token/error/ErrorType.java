package stream.validation.token.error;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@AllArgsConstructor
public enum ErrorType {
    INVALID_REQUEST_FIELD("EQ-3034015", "Invalid request", "Invalid request");

    private String errorCode;
    private String message;
    private String details;

}
