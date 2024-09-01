package url;
import java.net.URLEncoder;

//import com.kintana.core.util.URLDecoder;
//import com.kintana.core.util.URLEncoder;




public class URLEscapeEncoding {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		String unencodedStr = "<>&\"' ";
		String encoded = URLEncoder.encode(unencodedStr);
		System.out.println("1encoded: " + encoded);
		//String decoded = URLDecoder.decode(encoded);
		//System.out.println("1decoded: " + decoded);
		unencodedStr = "&lt;&gt;&amp;&quot;&#39;&#;";
		encoded = URLEncoder.encode(unencodedStr);
		System.out.println("2encoded: " + encoded);
		//decoded = URLDecoder.decode(encoded);
		//System.out.println("2decoded: " + decoded);
	}

}
