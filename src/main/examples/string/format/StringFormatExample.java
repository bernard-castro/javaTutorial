package string.format;

import com.bhn.general.util.Guid;

public class StringFormatExample {

    public static void main(String[] args) {

        String lineItemId = "0XNXXGZT77VPFZ5TRR2TY2MY7C";

        String  processingType = "profiler";

        String errorMessage = String.format(
                "WebServiceClientException caught in CardServiceImpl.activateCard - statusCode: %s - cardId: %s - lineItemId: %s - requestId: %s - processingType: %s - details: %s",
                getStatusCode(), getCardId(), lineItemId,
                getRequestId(), processingType , getContent());
        System.out.println(errorMessage);
    }

    private static String getContent() {
        return "This is a String content.";
    }

    private static String getRequestId() {
        return "0XNXXGZT77VPFZ5TRR2TY2MY7C";
    }

    private static Guid getCardId() {
        return new Guid();
    }

    private static int getStatusCode() {
        return 409;
    }
}
