package json;

import com.bhn.utilities.Guid;

public class SampleOrderRequest {

    public SampleOrderRequest(Guid fulfillmentOrderId) {
        this.fulfillmentOrderId = fulfillmentOrderId;
    }

    public Guid fulfillmentOrderId;
}
