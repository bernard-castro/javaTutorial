package pattern;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DateMatcher {
	public DateMatcher() {
		String aDate = "date: 12-15-2003";
		Pattern datePattern = Pattern.compile("date: (\\d{2})-(\\d{2})-(\\d{4})");
		Matcher dateMatcher = datePattern.matcher(aDate);
		if (dateMatcher.find()) {
			System.out.println("Month is: " + dateMatcher.group(1));
			System.out.println("Day is:   " + dateMatcher.group(2));
			System.out.println("Year is:  " + dateMatcher.group(3));
		}
	}

	public static void main(String[] args) {
		new DateMatcher();
	}
}
