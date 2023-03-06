package stream.validation.token.error;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collections;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private String errorCode;

    private String errorMessage;

    private String details;

    private String correlationId;

    private List<AdditionalInfo> additionalInfo;

    public ErrorResponse(ErrorType errorType, String details, String property, String correlationId) {
        this.errorCode = errorType.getErrorCode();
        this.errorMessage = errorType.getMessage();
        this.details = errorType.getDetails();
        this.correlationId = correlationId;
        this.additionalInfo = Collections.singletonList(new AdditionalInfo(property, errorType.getDetails()));
    }

    public ErrorResponse(ErrorType errorType, String property, String correlationId) {
        this.errorCode = errorType.getErrorCode();
        this.errorMessage = errorType.getMessage();
        this.details = errorType.getDetails();
        this.correlationId = correlationId;
        this.additionalInfo = Collections.singletonList(new AdditionalInfo(property, errorType.getDetails()));
    }

}
