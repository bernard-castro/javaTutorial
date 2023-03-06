package locale;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;


public class LocaleEquals {

	public static void main(String args[]) throws ParseException
	{
		Locale frLocale = Locale.FRANCE;
		System.out.println("frLocale.getLanguage(): \"" + frLocale.getLanguage() + "\"");
		System.out.println("frLocale.getCountry(): \"" + frLocale.getCountry() + "\"");
		System.out.println("frLocale.getVariant(): \"" + frLocale.getVariant() + "\"");

		Locale ruLocale = new Locale("ru", "RU");
		System.out.println("ruLocale.getLanguage(): \"" + ruLocale.getLanguage() + "\"");
		System.out.println("ruLocale.getCountry(): \"" + ruLocale.getCountry() + "\"");
		System.out.println("ruLocale.getVariant(): \"" + ruLocale.getVariant() + "\"");

		Locale enLocale = Locale.ENGLISH;
		System.out.println("enLocale.getLanguage(): \"" + enLocale.getLanguage() + "\"");
		System.out.println("enLocale.getCountry(): \"" + enLocale.getCountry() + "\"");
		System.out.println("enLocale.getVariant(): \"" + enLocale.getVariant() + "\"");

	}
}
