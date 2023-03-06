package dateandtime;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


public class DateTimeLocalesRU {

	public static void main(String args[]) throws ParseException
	{
		Date today;
		DateFormat dateFormatter;

		today = new Date();

		Locale currentLocale = new Locale("ru", "RU");
		System.out.println(currentLocale.toString() + " dateFormatter");
		dateFormatter = DateFormat.getDateInstance(DateFormat.DEFAULT, currentLocale);
		System.out.println("DEFAULT: " + dateFormatter.format(today));
		SimpleDateFormat sdf = (SimpleDateFormat) dateFormatter;
		System.out.println("DEFAULT Pattern: " + sdf.toPattern());

		dateFormatter = DateFormat.getDateInstance(DateFormat.SHORT, currentLocale);
		System.out.println("\nSHORT: " + dateFormatter.format(today));
		sdf = (SimpleDateFormat) dateFormatter;
		System.out.println("SHORT Pattern: " + sdf.toPattern());

		dateFormatter = DateFormat.getDateInstance(DateFormat.MEDIUM, currentLocale);
		System.out.println("\nMEDIUM: " + dateFormatter.format(today));
		sdf = (SimpleDateFormat) dateFormatter;
		System.out.println("MEDIUM Pattern: " + sdf.toPattern());

		dateFormatter = DateFormat.getDateInstance(DateFormat.LONG, currentLocale);
		System.out.println("\nLONG: " + dateFormatter.format(today));
		sdf = (SimpleDateFormat) dateFormatter;
		System.out.println("LONG Pattern: " + sdf.toPattern());

		String longDate = dateFormatter.format(today);

		System.out.println("\nsdf.toPattern(): " + sdf.toPattern());
		sdf = new SimpleDateFormat(sdf.toPattern(), currentLocale);
		Date dateParsed = sdf.parse(longDate);
		System.out.println("dateParsed: " + dateParsed);

//		String s = sdf.toPattern().replaceAll("'", "\"");
//		System.out.println("\nLONG Pattern s: " + s);
//		sdf = new SimpleDateFormat(s, currentLocale);
//		dateParsed = sdf.parse(longDate);
//		System.out.println("\ndateParsed: " + dateParsed);

//		dateFormatter = DateFormat.getDateInstance(DateFormat.FULL, currentLocale);
//		System.out.println("\nFULL: " + dateFormatter.format(today));
//		sdf = (SimpleDateFormat) dateFormatter;
//		System.out.println("FULL Pattern: " + sdf.toPattern());

	}
}
