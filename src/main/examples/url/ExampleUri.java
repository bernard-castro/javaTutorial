package url;

import java.net.URI;
import java.net.URISyntaxException;


public class ExampleUri {

    public static void main(String[] args) {
        try {
            URI uri = new URI("https//api.*.blackhawknetwork.com/v2/FulfillmentOrderProcessing/getAllFulfillmentOrders/GetAllFulfillmentOrders?$sortKey=createdTimestamp&$ascending=false&$criteria=and(eq(externalOrderId,\"OWPQYN\"),eq(source,\"GCM-DROPSHIP\"))");
            //URI uri = new URI("https//api.*.blackhawknetwork.com/v2/FulfillmentOrderProcessing/getAllFulfillmentOrders/GetAllFulfillmentOrders?$sortKey=createdTimestamp&$ascending=false&$criteria=and(eq(externalOrderId,%22OWPQYN%22),eq(source,%22GCM-DROPSHIP%22))");
        } catch (URISyntaxException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        

    }

}
