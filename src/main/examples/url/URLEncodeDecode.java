package url;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;

public class URLEncodeDecode {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		String urlEncoded = "EAAgOk5icm3H7cQL35iuBGvaBNEJs4ak0ZweIuhR0EqYSeR+yk2xRgyU/7jS2jMXqaRvQcP7A7pXcA7uw+CUO+TyspWaCTMY4xxo8PC4P3OXAeU5HjiggU+QfbNdVaCeeRDrvqDe1whwUkUutTr0KQRyrQ==";
		System.out.println(urlEncoded);
		try {
			urlEncoded = URLEncoder.encode(urlEncoded, "ISO-8859-1");
		} catch(UnsupportedEncodingException uee) {
		}
		System.out.println(urlEncoded);
		String urlDecoded = urlEncoded;
		try {
			urlDecoded = URLDecoder.decode(urlDecoded, "ISO-8859-1");
		} catch(UnsupportedEncodingException uee) {
		}
		System.out.println(urlDecoded);
	}

}
