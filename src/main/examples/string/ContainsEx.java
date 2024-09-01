package string;



public class ContainsEx {

    public static void main(String[] args) {
        
        String error = "retrieveDropshipOrder(OutboundProcess): class com.bhn.webservice.exceptions.ResourceNotFoundException : The requested resource does not exist.";

        System.out.println(error.contains("ResourceNotFoundException"));


    }

}
