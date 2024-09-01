package dateandtime;

import java.util.Calendar;
import java.util.Date;

public class CalVsDate {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Date d = new Date();
		Calendar c = Calendar.getInstance();
		System.out.println(d.getTime());
		System.out.println(c.getTimeInMillis());
	}

}
