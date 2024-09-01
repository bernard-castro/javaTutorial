package pattern;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JSessionID {
	public JSessionID() {
		String jSessionID = "0730495650DB10738672580512336407.prod";
		Pattern datePattern = Pattern.compile("^[A-F0-9]{32}\\.[//_ a-zA-Z0-9\\s.\\-]{0,999}$");
		Matcher dateMatcher = datePattern.matcher(jSessionID);
		System.out.println("dateMatcher.matches(): " + dateMatcher.matches());

		jSessionID = "ID0730495650DB10738672580512336407.prod";
		datePattern = Pattern.compile("^[A-FI0-9]{34}\\.[//_ a-zA-Z0-9\\s.\\-]{0,999}$");
		dateMatcher = datePattern.matcher(jSessionID);
		System.out.println("dateMatcher.matches(): " + dateMatcher.matches());

		jSessionID = "J2EE17650000ID0730495650DB10738672580512336407.prod";
		datePattern = Pattern.compile("^[A-FJI0-9]{46}\\.[//_ a-zA-Z0-9\\s.\\-]{0,999}$");
		dateMatcher = datePattern.matcher(jSessionID);
		System.out.println("dateMatcher.matches(): " + dateMatcher.matches());

		jSessionID = "(J2EE17650000)ID0730495650DB10738672580512336407.prod";
		datePattern = Pattern.compile("^[A-F\\(\\)JI0-9]{32,48}\\.[//_ a-zA-Z0-9\\s.\\-]{0,999}$");
		dateMatcher = datePattern.matcher(jSessionID);
		System.out.println("dateMatcher.matches(): " + dateMatcher.matches());

		// From ^[A-F0-9]{32}\\.[//_ a-zA-Z0-9\\s.\\-]{0,999}$
		// To   ^[A-F\(\)JI0-9]{32,48}\.[//_ a-zA-Z0-9\s.\-]{0,999}$
	}

	public static void main(String[] args) {
		new JSessionID();
	}
}
