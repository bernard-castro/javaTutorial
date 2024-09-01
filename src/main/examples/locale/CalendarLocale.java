package locale;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;


public class CalendarLocale {

	public static void main(String[] args) {
		//Locale loc =  new Locale("ru", "RU");
		Locale loc =  new Locale("en", "US");
		System.out.println(loc.getLanguage());
		System.out.println(loc.getCountry());
		System.out.println(loc.toString());
		Calendar c = Calendar.getInstance(loc);
		SimpleDateFormat df = new SimpleDateFormat("E", loc);
		System.out.println(df.format(c.getTime()));
	}

}
