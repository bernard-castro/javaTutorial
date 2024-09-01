package dateandtime;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class TimeZoneTest {

	public static void main(String args[]) throws ParseException {
		TimeZone timeZone = TimeZone.getDefault();
		System.out.println("timeZone.getDisplayName(): "
				+ timeZone.getDisplayName());
		System.out.println("timeZone.getDSTSavings(): "
				+ timeZone.getDSTSavings());
		System.out.println("timeZone.getID(): " + timeZone.getID());
		System.out.println("timeZone.getRawOffset(): "
				+ timeZone.getRawOffset());
		String[] strArr = timeZone.getAvailableIDs();
		for (String id : strArr) {
			System.out.println("      id: " + id);

		}
		System.out.println("timeZone.getDefault(): " + timeZone.getDefault());
		timeZone.setID("America/Los_Angeles");
		System.out.println("timeZone.getDisplayName(): "
				+ timeZone.getDisplayName());
		timeZone.setRawOffset(-28800000);
		System.out.println("timeZone.getDisplayName(): "
				+ timeZone.getDisplayName());
		// timeZone.setDefault(TimeZone);
		TimeZone tz = TimeZone.getTimeZone("GMT");

//		Calendar c1 = Calendar.getInstance();
		Calendar c2 = Calendar.getInstance(tz);
//		c1.set(Calendar.ERA, c2.get(Calendar.ERA));
//		c1.set(Calendar.YEAR, c2.get(Calendar.YEAR));
//		c1.set(Calendar.MONTH, c2.get(Calendar.MONTH));
//		c1.set(Calendar.WEEK_OF_YEAR, c2.get(Calendar.WEEK_OF_YEAR));
//		c1.set(Calendar.WEEK_OF_MONTH, c2.get(Calendar.WEEK_OF_MONTH));
//		c1.set(Calendar.DAY_OF_MONTH, c2.get(Calendar.DAY_OF_MONTH));
//		c1.set(Calendar.DAY_OF_YEAR, c2.get(Calendar.DAY_OF_YEAR));
//		c1.set(Calendar.DAY_OF_WEEK, c2.get(Calendar.DAY_OF_WEEK));
//		c1.set(Calendar.DAY_OF_WEEK_IN_MONTH,
//				c2.get(Calendar.DAY_OF_WEEK_IN_MONTH));
//		c1.set(Calendar.AM_PM, c2.get(Calendar.AM_PM));
//		c1.set(Calendar.HOUR, c2.get(Calendar.HOUR));
//		c1.set(Calendar.HOUR_OF_DAY, c2.get(Calendar.HOUR_OF_DAY));
//		c1.set(Calendar.MINUTE, c2.get(Calendar.MINUTE));
//		c1.set(Calendar.SECOND, c2.get(Calendar.SECOND));
//		c1.set(Calendar.MILLISECOND, c2.get(Calendar.MILLISECOND));
//		c1.set(Calendar.ZONE_OFFSET, c2.get(Calendar.ZONE_OFFSET));
//		c1.set(Calendar.DST_OFFSET, c2.get(Calendar.DST_OFFSET));

		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
		String dateStr = "" + c2.get(Calendar.YEAR)
				+ getLeadingZeroesPadding((c2.get(Calendar.MONTH) + 1), 2)
				+ getLeadingZeroesPadding(c2.get(Calendar.DAY_OF_MONTH), 2)
				+ getLeadingZeroesPadding(c2.get(Calendar.HOUR_OF_DAY), 2)
				+ getLeadingZeroesPadding(c2.get(Calendar.MINUTE), 2)
				+ getLeadingZeroesPadding(c2.get(Calendar.SECOND), 2)
				+ getLeadingZeroesPadding(c2.get(Calendar.MILLISECOND), 3);
		System.out.println("dateStr: " + dateStr);
		Date utilDate = sdf.parse(dateStr);
		Timestamp ts = new Timestamp(utilDate.getTime());
		System.out.println("ts: " + ts);

		Date date = new Date();
//		String formatPattern = "yyyyMMddHHmmssSSS";
		String formatPattern = "yyyy-MM-dd HH:mm:ss.SSS";
		sdf = new SimpleDateFormat(formatPattern);
		sdf.setTimeZone(tz);
		System.out.println(sdf.format(date));


	}

	public static String getLeadingZeroesPadding(int number, int length) {
		String numStr = String.valueOf(number);
		if (numStr.length() < length) {
			for (int i = 0; i < (length - numStr.length()); i++) {
				numStr = "0" + numStr;
			}
		}
		return numStr;
	}
}
