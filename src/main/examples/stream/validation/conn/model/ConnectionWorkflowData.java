package stream.validation.conn.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ConnectionWorkflowData {
    private ConnectionRequest connectionRequest;
    private String primaryZSidePortUUID;
    private String primaryPortUUID;
    private String requestType;
    private String desc;
    private String maxBandwidth;
    private String workFlowSubtype;
    private boolean redundancyRequest;
    private String equinixStatus;
    private String providerStatus;
    private String error;
    private String version;
    private boolean isRedundantGroupMigration;
    private String jsonPatch;
}
