package encoding;

import java.util.Base64;

public class Base64EncodingEx {

    public static void main(String[] args) {
        String originalInput = "test input: /errorTest.html,A#blogPage,/form.html,/whitelistLinks.html,A#preRenderLink,/customEvents.html,/pages/home.html";
        String encodedString = Base64.getEncoder().encodeToString(originalInput.getBytes());
        System.out.println(originalInput);
        //Note how we retrieve the full Encoder API via the simple getEncoder() utility method.

        //Let’s now decode that String back to the original form:

        byte[] decodedBytes = Base64.getDecoder().decode(encodedString);
        String decodedString = new String(decodedBytes);
        System.out.println(decodedString);
    }
}
