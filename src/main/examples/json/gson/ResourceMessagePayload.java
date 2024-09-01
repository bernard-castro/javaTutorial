package json.gson;

import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceMessagePayload {

    private String productReferenceId;
    private String billingAccountId;
    private String productType;
    private String projectId;
    private String name;
    private String status;
    private String orderNumber;
    private Map<String, String> payload;

    /**
     * Default Constructor
     */
    public ResourceMessagePayload() {
    }

    /**
     * Create Payload
     *
     * @param productReferenceId
     * @param billingAccountId
     * @param productType
     * @param projectId
     * @param name
     * @param status
     */
    public ResourceMessagePayload(String productReferenceId, String billingAccountId, String productType, String projectId, String name, String status) {
        this.productReferenceId = productReferenceId;
        this.billingAccountId = billingAccountId;
        this.productType = productType;
        this.projectId = projectId;
        this.name = name;
        this.status = status;
    }

    /**
     * Update Payload
     *
     * @param productReferenceId
     * @param projectId
     * @param orderNumber
     * @param billingAccountId
     * @param payload
     */
    public ResourceMessagePayload(String productReferenceId, String projectId, String orderNumber, String billingAccountId, String name, Map<String, String> payload) {
        this.productReferenceId = productReferenceId;
        this.projectId = projectId;
        this.orderNumber = orderNumber;
        this.billingAccountId = billingAccountId;
        this.name = name;
        this.payload = payload;
    }

    /**
     * Delete Payload
     * @param productReferenceId
     */
    public ResourceMessagePayload(String productReferenceId, String projectId) {
        this.productReferenceId = productReferenceId;
        this.projectId = projectId;
    }

}
