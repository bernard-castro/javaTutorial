package enum1;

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
        switch(httpMethod) {
        case POST:
            return CREATE;
        case GET:
            return READ;
        case DELETE:
            return DELETE;
        case PATCH:
        case PUT:
            return UPDATE;
        default:
            throw new RuntimeException("Action not found");
        }
    }

    public static String getIamAction(HttpMethod httpMethod, String resourceType) {
        ActionEnum action;
        switch(httpMethod) {
        case POST:
            action = IAM_CREATE;
            break;
        case GET:
            action = IAM_READ;
            break;
        case DELETE:
            action = IAM_DELETE;
            break;
        case PATCH:
        case PUT:
            action = IAM_UPDATE;
            break;
        default:
            action = UNKNOWN;
        }

        return String.format("networkedge.%s.%s", StringUtils.remove(resourceType, "_"), action.value).toLowerCase();
    }
}
