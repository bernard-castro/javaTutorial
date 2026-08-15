package stream.validation.conn;

import java.util.Objects;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import stream.validation.conn.error.AdditionalDetails;
import stream.validation.conn.error.ConnectionManagementException;
import stream.validation.conn.error.ErrorResponse;
import stream.validation.conn.error.ErrorType;

@Slf4j
public class CommonValidator {

    public ConnectionValidationRule validateBandwidthPresence = (request) -> {
        if (Objects.isNull(request.getConnectionRequest().getBandwidth())) {
            log.error("ALERT :: Invalid value for bandwidth. correlationId: {}", request.getConnectionRequest().getCorrelationId());
            throw new ConnectionManagementException(
                    new ErrorResponse(ErrorType.INVALID_VALUE, "Bandwidth cannot be empty",
                            request.getConnectionRequest().getCorrelationId(), AdditionalDetails.PAYLOAD_BANDWIDTH_PATH.property,
                            AdditionalDetails.PAYLOAD_BANDWIDTH_PATH.reason));
        }
    };

    public ConnectionValidationRule validateNegativeBandwidthValue = (request) -> {
        Long bandwidth = request.getConnectionRequest().getBandwidth();
        if (Objects.nonNull(bandwidth) && bandwidth <= 0) {
            log.error("Speed Validation Failed: Request Speed should be greater than 0  for connection." +
                    "correlationId: {}", request.getConnectionRequest().getCorrelationId());
            throw new ConnectionManagementException(
                    new ErrorResponse(
                            ErrorType.INVALID_VALUE, "Value should be greater than 0",
                            request.getConnectionRequest().getCorrelationId(),
                            AdditionalDetails.PAYLOAD_BANDWIDTH_PATH.property,
                            AdditionalDetails.PAYLOAD_BANDWIDTH_PATH.reason));
        }
    };

    long maxSpeedAllowed = 1000000000;

    public ConnectionValidationRule validateMaxBandwidthAllowed = (request) -> {
        Long bandwidth = getByteSpeed(request.getConnectionRequest().getBandwidth(), "MB");
        if (Objects.nonNull(bandwidth) && bandwidth > maxSpeedAllowed) {
            log.error("Invalid Speed in the connectionRequest request - Speed greater than allowed limit. correlationId: {}", request.getConnectionRequest().getCorrelationId());
            throw new ConnectionManagementException(new ErrorResponse(ErrorType.SPEED_LIMIT_EXCEEDED,
                    "Speed greater than " + maxSpeedAllowed / 1000000 + " Mbps is not allowed",
                    request.getConnectionRequest().getCorrelationId(), AdditionalDetails.PAYLOAD_BANDWIDTH_PATH.property,
                    AdditionalDetails.PAYLOAD_BANDWIDTH_PATH.reason));
        }
    };

    public Long getByteSpeed(Long speed, String unit) {
        Long byteSpeed = 0L;
        if (StringUtils.isNotEmpty(unit) && unit.equalsIgnoreCase("GB") && speed != null) {
            byteSpeed = speed.longValue() * 1000000000;
        } else if (speed != null) {
            byteSpeed = speed.longValue() * 1000000;
        }
        return byteSpeed;
    }
}
