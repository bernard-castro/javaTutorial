package stream.validation.conn.error;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonIgnoreProperties(ignoreUnknown = true)
public @Data class ErrorResponse {

    private String errorCode;
    private String errorMessage;
    private String help;
    private String details;
    private String correlationId;
    private List<AdditionalInfo> additionalInfo;

    public ErrorResponse (String code, String message){
        this.errorCode = code;
        this.errorMessage = message;
    }

    public ErrorResponse(ErrorType ErrorType, String details, String correlationId) {
        this.errorCode = ErrorType.getErrorCode();
        this.errorMessage = ErrorType.getErrorMessage();
        this.details = details;
        this.correlationId = correlationId;
    }

    public ErrorResponse(ErrorType ErrorType, String details, String correlationId, String property, String reason) {
        this.errorCode = ErrorType.getErrorCode();
        this.errorMessage = ErrorType.getErrorMessage();
        this.details = details;
        this.correlationId = correlationId;
        this.additionalInfo = List.of(AdditionalInfo.builder().property(property).reason(reason).build());
    }

    public ErrorResponse(ErrorType ErrorType, String correlationId, String property, String reason) {
        this.errorCode = ErrorType.getErrorCode();
        this.errorMessage = ErrorType.getErrorMessage();
        this.correlationId = correlationId;
        this.additionalInfo = List.of(AdditionalInfo.builder().property(property).reason(reason).build());
    }

    public ErrorResponse(String errorCode, String errorMessage, String details, String correlationId, String property, String reason){
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.details = details;
        this.correlationId = correlationId;
        this.additionalInfo = List.of(AdditionalInfo.builder().property(property).reason(reason).build());
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AdditionalInfo{
        private String property;
        private String reason;
        private String errorMessageKey;
        private String detailsKey;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;

        ErrorResponse that = (ErrorResponse) o;

        if (!getErrorCode().equals(that.getErrorCode())) return false;
        return getErrorMessage().equals(that.getErrorMessage());
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + getErrorCode().hashCode();
        result = 31 * result + getErrorMessage().hashCode();
        return result;
    }
}
