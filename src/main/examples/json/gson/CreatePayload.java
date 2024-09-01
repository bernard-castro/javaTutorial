package json.gson;

import com.google.gson.Gson;

public class CreatePayload extends GenericPayload {
    /*
{
  "productReferenceId": "1234",
  "billingAccountId": "12334",
  "product": "Router",
  "projectId": "12354",
  "resourceName": "Test Router",
  "status": "ACTIVE"
}
     */

	private String billingAccountId;
    private String product;
    private String projectId;
    private String resourceName;
    private ResourceStatus status;

    public CreatePayload(String productReferenceId, String billingAccountId, String product, String projectId,
			String resourceName, ResourceStatus status) {
		super();
		this.productReferenceId = productReferenceId;
		this.billingAccountId = billingAccountId;
		this.product = product;
		this.projectId = projectId;
		this.resourceName = resourceName;
		this.status = status;
	}

    @Override
    public String toString() {
    	return new Gson().toJson(this);
    }
}
