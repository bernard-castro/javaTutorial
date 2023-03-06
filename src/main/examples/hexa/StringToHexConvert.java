package hexa;
/**
 * Convert a String to Hexa decimal form.
 */
import java.io.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

class StringToHexConvert {

	String stringToHex(String str) {
		char[] chars = str.toCharArray();
		StringBuffer strBuffer = new StringBuffer();
		for (int i = 0; i < chars.length; i++) {
			strBuffer.append("\\u00").append(Integer.toHexString((int) chars[i]));
		}
		return strBuffer.toString();
	}

	public static void main(String[] args) throws IOException {
		Date today = new Date();
		Locale currentLocale = new Locale("ru", "RU");

		DateFormat dateFormatter = DateFormat.getDateInstance(DateFormat.LONG, currentLocale);
		System.out.println("\nLONG: " + dateFormatter.format(today));
		SimpleDateFormat sdf = (SimpleDateFormat) dateFormatter;
		System.out.println("LONG Pattern: " + sdf.toPattern());

		String inputString = sdf.toPattern();
		StringToHexConvert obj = new StringToHexConvert();
		String hexString = obj.stringToHex(inputString);
		System.out.println("String in hexa form : " + hexString);

		char[] chars = {'\u0064', '\u0020', '\u004d', '\u004d', '\u004d', '\u004d', '\u0020', '\u0079', '\u0079', '\u0079', '\u0079', '\u0020', '\'', '\u0433', '\u002e', '\''};
		StringBuffer strBuffer = new StringBuffer();
		for (int i = 0; i < chars.length; i++) {
			strBuffer.append(chars[i]);
		}
		System.out.println("strBuffer.toString() : " + strBuffer.toString());
	}
}
