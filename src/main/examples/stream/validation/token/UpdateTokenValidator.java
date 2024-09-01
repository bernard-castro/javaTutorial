package stream.validation.token;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.MDC;
import stream.validation.token.error.AdditionalInfo;
import stream.validation.token.error.ErrorResponse;
import stream.validation.token.error.ErrorType;
import stream.validation.token.error.TokenException;
import stream.validation.token.model.OperationType;
import stream.validation.token.model.UpdateRequest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static stream.validation.token.error.ErrorType.INVALID_REQUEST_FIELD;

@Slf4j
public class UpdateTokenValidator {
    public static void main(String[] args) {
        UpdateTokenValidator updateTokenValidator = new UpdateTokenValidator();
    }

    public void updateRequestValidations(List<UpdateRequest> updateRequests, String serviceTokenUuid) {
        List<ErrorResponse> connectionErrors = validate(updateRequests, serviceTokenUuid);
        if (CollectionUtils.isNotEmpty(connectionErrors)) {
            throw new TokenException(connectionErrors);
        }
    }

    public List<ErrorResponse> validate(List<UpdateRequest> updateRequests, String serviceTokenUuid) {
        List<ErrorResponse> errorMessages = new ArrayList<>();
        log.info("validating update request common payload values");
        getUpdateRequestRules()
                .forEach(updateRequestRule -> updateRequestRule
                        .validate(updateRequests.get(0), errorMessages));
        log.info("All update request validators passed");
        return errorMessages;
    }

    private Stream<UpdateRequestRule> getUpdateRequestRules() {
        return Stream.of(
                allowedOperation,
                isPathValid,
                isValidValue
        );
    }

    static UpdateRequestRule allowedOperation = (request, errors) -> {
        if (StringUtils.isBlank(request.getOp()) || Arrays.stream(OperationType.values()).noneMatch(operation
                -> operation.getOperation().equalsIgnoreCase(request.getOp()))) {
            errors.add(buildErrorResponse(INVALID_REQUEST_FIELD,
                    "Invalid operation value. Allowed operation value is [ replace ]", "op"));
        }
    };

    static UpdateRequestRule isPathValid = (request, errors) -> {
        if (StringUtils.isBlank(request.getPath())) {
            errors.add(buildErrorResponse(INVALID_REQUEST_FIELD,
                    "path cannot be empty or null", "path"));
        }
    };

    static UpdateRequestRule isValidValue = (request, errors) -> {
        if (Objects.isNull(request.getValue()) || request.getValue().isNull()) {
            errors.add(buildErrorResponse(INVALID_REQUEST_FIELD,
                    "Value cannot be empty", "value"));
        }
    };

    public static ErrorResponse buildErrorResponse(ErrorType errorType, String details, String property) {
        return ErrorResponse.builder()
                .errorCode(errorType.getErrorCode())
                .errorMessage(errorType.getMessage())
                .additionalInfo(Stream.of(AdditionalInfo.builder().property(property).reason(details).build())
                        .collect(Collectors.toList()))
                .correlationId(getCorrelationId())
                .build();
    }

    public static String getCorrelationId() {
        Map<String, String> contextMap = MDC.getCopyOfContextMap();
        return null != contextMap && contextMap.containsKey("correlationId") ? contextMap
                .get("correlationId") : UUID.randomUUID().toString();
    }

}
