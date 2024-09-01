package stream.validation.token.model;

import lombok.Getter;

public enum OperationType {
    REPLACE("replace");

    @Getter
    private String operation;

    OperationType(String operation) {
        this.operation = operation;
    }
}
