package stream.validation.conn;

import stream.validation.conn.model.ConnectionWorkflowData;

import java.util.stream.Stream;

public interface ConnectionValidator<T> {

    default ConnectionWorkflowData validateRequestRules(Stream<ConnectionValidationRule> validationRules,
                                                        ConnectionWorkflowData request){
        validationRules.filter(rule ->{
            rule.validate(request);
            return false;
        }).findAny();
        return request;
    }

    ConnectionWorkflowData validatePort2PortCreateRequest(T request);

}
