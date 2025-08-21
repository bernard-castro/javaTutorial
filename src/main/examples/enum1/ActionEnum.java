package enum1;

import static org.springframework.http.HttpMethod.GET;
import static org.springframework.http.HttpMethod.PATCH;
import static org.springframework.http.HttpMethod.POST;
import static org.springframework.http.HttpMethod.PUT;

import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpMethod;

public enum ActionEnum {
    CREATE("CREATE"),
    READ("READ"),
    UPDATE("UPDATE"),
    DELETE("DELETE"),
    PLACE_VC_ORDER("PLACE_VC_ORDER"),
    IAM_CREATE("Create"),
    IAM_READ("View"),
    IAM_UPDATE("Modify"),
    IAM_DELETE("Delete"),
    IAM_PLACE_ORDER("PlaceOrder"),
    APPROVE_CONNECTION("APPROVE"),
    UNKNOWN("UNKNOWN");

    public static final String iamActionFormat = "networkedge.%s.%s";
    private final String value;

    ActionEnum(String value) {
        this.value = value;
    }

    public String value() {
        return this.value;
    }

    public static ActionEnum httpMethod(HttpMethod httpMethod) {
        if (httpMethod.equals(POST)) {
            return CREATE;
        } else if (httpMethod.equals(GET)) {
            return READ;
        } else if (httpMethod.equals(ActionEnum.DELETE)) {
            return DELETE;
        } else if (httpMethod.equals(PATCH) || httpMethod.equals(PUT)) {
            return UPDATE;
        }
        throw new RuntimeException("Action not found");
    }

    public static String getIamAction(HttpMethod httpMethod, String resourceType) {
        ActionEnum action;
        if (httpMethod.equals(POST)) {
            action = IAM_CREATE;
        } else if (httpMethod.equals(GET)) {
            action = IAM_READ;
        } else if (httpMethod.equals(ActionEnum.DELETE)) {
            action = IAM_DELETE;
        } else if (httpMethod.equals(PATCH) || httpMethod.equals(PUT)) {
            action = IAM_UPDATE;
        } else {
            action = UNKNOWN;
        }

        return String.format("networkedge.%s.%s", StringUtils.remove(resourceType, "_"), action.value).toLowerCase();
    }
}
