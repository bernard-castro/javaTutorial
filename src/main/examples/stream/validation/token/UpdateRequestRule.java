package stream.validation.token;

import stream.validation.token.error.ErrorResponse;
import stream.validation.token.model.UpdateRequest;

import java.util.List;

@FunctionalInterface
public interface UpdateRequestRule {

    void validate(UpdateRequest request, List<ErrorResponse> errors);
}
