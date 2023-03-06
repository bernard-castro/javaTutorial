package stream.validation.conn;

import lombok.extern.slf4j.Slf4j;
import stream.validation.conn.model.ConnectionWorkflowData;

import java.util.stream.Stream;

@Slf4j
public class ConnectionValidatorImpl implements ConnectionValidator<ConnectionWorkflowData> {

    CommonValidator commonValidator = new CommonValidator();

    public static void main(String[] args) {
        ConnectionValidatorImpl connectionValidator = new ConnectionValidatorImpl();
        ConnectionWorkflowData request = new ConnectionWorkflowData();
        connectionValidator.validatePort2PortCreateRequest(request);
    }

    @Override
    public ConnectionWorkflowData validatePort2PortCreateRequest(ConnectionWorkflowData request) {
        log.info("Validating port-2-port create connection request with correlationId: {}", request.getConnectionRequest().getCorrelationId());
        ConnectionWorkflowData workflowData = validateRequestRules(port2PortCreateValidationRules(), request);
        log.info("Successfully validated port-2-port create connection request. correlationId: {}", request.getConnectionRequest().getCorrelationId());
        return workflowData;
    }

    Stream<ConnectionValidationRule> port2PortCreateValidationRules() {
        return Stream.of(
                commonValidator.validateBandwidthPresence,
                commonValidator.validateNegativeBandwidthValue,
                commonValidator.validateMaxBandwidthAllowed
        );
    }

}
