package dateandtime;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;


public class DateTimeLocales {

	public static void main(String args[]) throws ParseException
	{
		Date today;
		DateFormat dateFormatter;
		DateFormat timeFormatter;
		DateFormat dateTimeFormatter;

		today = new Date();

		Locale currentLocale = Locale.FRANCE;
		System.out.println(currentLocale.toString() + " dateFormatter");
		dateFormatter = DateFormat.getDateInstance(DateFormat.DEFAULT, currentLocale);
		System.out.println("DEFAULT: " + dateFormatter.format(today));

		dateFormatter = DateFormat.getDateInstance(DateFormat.SHORT, currentLocale);
		System.out.println("SHORT: " + dateFormatter.format(today));

		dateFormatter = DateFormat.getDateInstance(DateFormat.MEDIUM, currentLocale);
		System.out.println("MEDIUM: " + dateFormatter.format(today));

		dateFormatter = DateFormat.getDateInstance(DateFormat.LONG, currentLocale);
		System.out.println("LONG: " + dateFormatter.format(today));

		dateFormatter = DateFormat.getDateInstance(DateFormat.FULL, currentLocale);
		System.out.println("FULL: " + dateFormatter.format(today));

		String pattern = "d MMMM yyyy";
		SimpleDateFormat sdf = new SimpleDateFormat(pattern, currentLocale);
		sdf.setLenient(false);
		sdf.setTimeZone(TimeZone.getTimeZone("GMT-8:00"));
		String dateStr ="8 juillet 2008";
		System.out.println("\nDate to parse: " + dateStr);
		Date date = sdf.parse(dateStr);
		System.out.println("parsedDate: " + date);
		dateStr ="8 juil. 2008";
		System.out.println("\nDate to parse: " + dateStr);
		date = sdf.parse(dateStr);
		System.out.println("parsedDate: " + date);
		dateStr ="8 juil 2008";
		System.out.println("\nDate to parse: " + dateStr);
		date = sdf.parse(dateStr);
		System.out.println("parsedDate: " + date);



//		System.out.println("\n" + currentLocale.toString() + " timeFormatter");
//		timeFormatter = DateFormat.getTimeInstance(DateFormat.DEFAULT, currentLocale);
//		System.out.println("DEFAULT: " + timeFormatter.format(today));
//
//		timeFormatter = DateFormat.getTimeInstance(DateFormat.SHORT, currentLocale);
//		System.out.println("SHORT: " + timeFormatter.format(today));
//
//		timeFormatter = DateFormat.getTimeInstance(DateFormat.MEDIUM, currentLocale);
//		System.out.println("MEDIUM: " + timeFormatter.format(today));
//
//		timeFormatter = DateFormat.getTimeInstance(DateFormat.LONG, currentLocale);
//		System.out.println("LONG: " + timeFormatter.format(today));
//
//		timeFormatter = DateFormat.getTimeInstance(DateFormat.FULL, currentLocale);
//		System.out.println("FULL: " + timeFormatter.format(today));
//
//		System.out.println("\n" + currentLocale.toString() + " dateTimeFormatter");
//		dateTimeFormatter = DateFormat.getDateTimeInstance(DateFormat.LONG, DateFormat.DEFAULT, currentLocale);
//		System.out.println("DEFAULT: " + dateTimeFormatter.format(today));
//
//		dateTimeFormatter = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT, currentLocale);
//		System.out.println("SHORT: " + dateTimeFormatter.format(today));
//
//		dateTimeFormatter = DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.MEDIUM, currentLocale);
//		System.out.println("MEDIUM: " + dateTimeFormatter.format(today));
//
//		dateTimeFormatter = DateFormat.getDateTimeInstance(DateFormat.LONG, DateFormat.LONG, currentLocale);
//		System.out.println("LONG: " + dateTimeFormatter.format(today));
//
//		dateTimeFormatter = DateFormat.getDateTimeInstance(DateFormat.FULL, DateFormat.FULL, currentLocale);
//		System.out.println("FULL: " + dateTimeFormatter.format(today));
	}
}
