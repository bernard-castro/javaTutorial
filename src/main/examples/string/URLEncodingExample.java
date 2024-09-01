package string;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;


public class URLEncodingExample {

    public static void main(String[] args) {
        String urlEncoded = "+=#!$*`@yahoo.com";
        System.out.println(urlEncoded);
        try {
            urlEncoded = URLEncoder.encode(urlEncoded, "UTF-8");
        } catch(UnsupportedEncodingException uee) {
        }
        System.out.println(urlEncoded);
        String urlDecoded = urlEncoded;
        try {
            urlDecoded = URLDecoder.decode(urlDecoded, "UTF-8");
        } catch(UnsupportedEncodingException uee) {
        }
        System.out.println(urlDecoded);
    }

}
