package dateandtime;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;

public class CalendarExample {

	public static void main(String args[]) throws ParseException {
		Calendar c = Calendar.getInstance();
		// Mon Jan 06 12:00:00 PST 2020
		c.set(2020, 0, 6, 12, 0, 0);
		Date expDate = c.getTime();
		c = Calendar.getInstance();
		System.out.println("expDate: " + expDate);
		System.out.println("c.get(Calendar.YEAR): " + c.get(Calendar.YEAR));
		System.out.println("c.get(Calendar.MONTH): " + c.get(Calendar.MONTH));
		System.out.println("c.get(Calendar.DATE): " + c.get(Calendar.DATE));
		System.out.println("c.get(Calendar.HOUR): " + c.get(Calendar.HOUR));
		System.out.println("c.get(Calendar.MINUTE): " + c.get(Calendar.MINUTE));
		System.out.println("c.get(Calendar.SECOND): " + c.get(Calendar.SECOND));
	}
}