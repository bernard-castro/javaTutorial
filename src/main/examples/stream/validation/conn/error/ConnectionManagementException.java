package stream.validation.conn.error;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ConnectionManagementException extends RuntimeException {
    private List<ErrorResponse> errorResponses = new ArrayList<>();

    public ConnectionManagementException(){
    }

    public ConnectionManagementException(ErrorResponse errorResponse){
        super(errorResponse.getErrorCode());
        errorResponses.add(errorResponse);
    }

    public ConnectionManagementException(List<ErrorResponse> errorResponse, Throwable t){
        super(t);
        this.errorResponses = errorResponse;
    }

    public ConnectionManagementException(List<ErrorResponse> errorResponse){
        super();
        this.errorResponses = errorResponse;
    }
}
