package dateandtime;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateFormatExample {

	public static void main(String args[]) throws ParseException {
		method1();
		method2();
	}

	public static void method1(){
		DateFormat formatter = new SimpleDateFormat(
				"yyyy-MM-dd'T'HH:mm:ss.SSSZ");
		Date date = null;
		try {
			date = formatter.parse("2012-10-09T21:41:36.775+0000");
			System.out.println(date);
		} catch (ParseException pe) {
		}
	}

	public static void method2(){
		DateFormat formatter = new SimpleDateFormat(
				"yyyy-MM-dd'T'HH:mm:ss.SSSZ");
		Date date = null;
		try {
			date = formatter.parse("2024-11-29T05:06:48.079-0800");
			System.out.println(date);
		} catch (ParseException pe) {
		}
	}
}
