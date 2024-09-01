package base64;

import java.util.Base64;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class EncoderEncodeToString {

	public static void main(String[] args) {
        String combinedCredentials = "kvHG5bzGH0YN19oWSbkYucIPCTWmTabQ:Bz5L0Y7kul5YZxGf";
        String authString = Base64.getEncoder().encodeToString(combinedCredentials.getBytes());
        String authorization = "Basic " + authString;
        log.info("authorization: {}", authorization);
	}

}
