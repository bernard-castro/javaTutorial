package dateandtime;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SimpleDateFormatTest {

	public static void main(String args[]) throws ParseException {
		Locale locale = new Locale("", "cs");
		SimpleDateFormat sdf = new SimpleDateFormat("MMM yy", locale);
		System.out.println("" + sdf.format(new Date()));
		locale = new Locale("CZ", "cs");
		sdf = new SimpleDateFormat("MMMM yy", locale);
		System.out.println("" + sdf.format(new Date()));
		sdf = new SimpleDateFormat("MMM yy", locale);
		System.out.println("" + sdf.format(new Date()));
		sdf = new SimpleDateFormat("MM yy", locale);
		System.out.println("" + sdf.format(new Date()));
		sdf = new SimpleDateFormat("M yy", locale);
		System.out.println("" + sdf.format(new Date()));
		locale = new Locale("US", "en");
		sdf = new SimpleDateFormat("MMM yy", locale);

		Date date = sdf.parse("Jan 10");
		System.out.println("" + date.toString());
		locale = new Locale("CZ", "cs");
		sdf = new SimpleDateFormat("MMMM yy", locale);
		System.out.println("" + sdf.format(date));

		locale = new Locale("US", "en");
		sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", locale);
		System.out.println("" + sdf.format(new Date()));
	}
}
