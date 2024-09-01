package stream.validation.token.error;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class TokenException extends RuntimeException {

    private final List<ErrorResponse> messages = new ArrayList<>();

    public TokenException(List<ErrorResponse> errors) {
        this.messages.addAll(errors);
    }

    public TokenException(ErrorResponse error, String message) {
        super(message);
        this.messages.add(error);
    }

    public TokenException(List<ErrorResponse> errors, Throwable t) {
        super(t);
        this.messages.addAll(errors);
    }

    public TokenException(ErrorResponse errors, Throwable t) {
        super(t);
        this.messages.add(errors);
    }

    public TokenException(ErrorResponse error) {
        super("");
        messages.add(error);
    }
}
