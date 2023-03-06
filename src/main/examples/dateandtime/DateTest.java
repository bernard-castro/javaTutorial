package dateandtime;

import java.text.ParseException;

import java.util.Date;

public class DateTest {

	public static void main(String args[]) throws ParseException {
		System.out.println("" + new Date().toString());
		System.out.println("" + (new Date().getYear() + 1900));
	}
}
