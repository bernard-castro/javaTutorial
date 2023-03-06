package dateandtime;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class DateFormatter {

	/**
	 * Formats the Date based on a patterd
	 * 
	 * @param date The Date object
	 * @param datePattern The format pattern
	 * @return The formatted date
	 */
	public static String formatDateToString(Date date, String datePattern) {
		if (date == null) {
			return "";
		}
		SimpleDateFormat formatter = new SimpleDateFormat(datePattern);
		return formatter.format(date);
	}

	/**
	 * Formats a date string to Date
	 * 
	 * @param dateString The date in string format
	 * @param dateFormat The pattern of date string
	 * @return java.util.Date
	 */
	public static Date convertStringToDate(String date, String format)
			throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat(format);
		Date utilDate = sdf.parse(date);
		return utilDate;
	}

	/**
	 * Formats a date string to Date
	 * 
	 * @param dateString The date in string format
	 * @param dateFormat The pattern of date string
	 * @return The Timestamp object
	 */
	public static Timestamp convertStringToTimestamp(String date, String format)
			throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat(format);
		Date utilDate = sdf.parse(date);
		Timestamp timestamp = new Timestamp(utilDate.getTime());
		return timestamp;
	}

	/**
	 * This method converts the Date to Timestamp
	 * 
	 * @param date The Date object
	 * @return The Timestamp object
	 */
	public static Timestamp convertDateToTimestamp(Date date) {
		if (date == null) {
			return null;
		}
		Timestamp timestamp = new Timestamp(date.getTime());
		return timestamp;
	}

	/**
	 * This method converts the Date to Timestamp
	 * 
	 * @param timestamp The Timestamp object
	 * @return The Date object
	 */
	public static Date convertTimestampToDate(Timestamp timestamp) {
		if (timestamp == null) {
			return null;
		}
		Date date = new Date(timestamp.getTime());
		return date;
	}

	/**
	 * This method converts the Date to Timestamp
	 * 
	 * @param timestamp The Timestamp object
	 * @return The Date object
	 */
	public static String convertTimestampToString(Timestamp timestamp, String format) {
		Date date = convertTimestampToDate(timestamp);
		String dateStr = formatDateToString(date, format);
		return dateStr;
	}

	public static Timestamp convertToGmtTimestamp(Date date) {
		String formatPattern = "yyyy-MM-dd HH:mm:ss.SSS";
		SimpleDateFormat sdf = new SimpleDateFormat(formatPattern);
		TimeZone tz = TimeZone.getTimeZone("GMT");
		sdf.setTimeZone(tz);
		String dateStr = sdf.format(date);

		Timestamp ts = convertToTimestamp(dateStr, formatPattern);
		return ts;
	}

	public static Timestamp convertToPstTimestamp(Date date) {
		String formatPattern = "yyyy-MM-dd HH:mm:ss.SSS";
		SimpleDateFormat sdf = new SimpleDateFormat(formatPattern);
		TimeZone tz = TimeZone.getTimeZone("GMT");
		sdf.setTimeZone(tz);
		String dateStr = sdf.format(date);

		Timestamp ts = convertToTimestamp(dateStr, formatPattern);
		return ts;
	}

	public static Timestamp convertToTimestamp(String dateStr, String formatPattern) {
		SimpleDateFormat sdf = new SimpleDateFormat(formatPattern);
		Date utilDate = null;
		Timestamp ts = null;
		try {
			utilDate = sdf.parse(dateStr);
			ts = new Timestamp(utilDate.getTime());
		} catch (ParseException pe) {
		}
		return ts;
	}

	public static Timestamp addMinutesToTimestamp(Timestamp timestamp, long minutes) {
		long time = timestamp.getTime();
		time += minutes;
		Timestamp ts = new Timestamp(time);
		return ts;
	}

	public static String[] convertTimeToHrsMinsSecs(long time) {
		long hrs = time / 3600000;
		long rem = time % 3600000;
		long mins = time / 60000;
		rem = time % 60000;
		long secs = rem/1000;
		return new String[]{String.valueOf(hrs), String.valueOf(mins), String.valueOf(secs)};
	}

	public static String convertTimeToMins(long time) {
		long mins = time / 60000;
		long rem = time % 60000;
		long secs = rem/1000;
		if (secs > 0) {
			mins = mins + 1;
		}
		return String.valueOf(mins);
	}

	public static int getMonth(Timestamp timestamp) {
		if (timestamp != null) {
			Calendar c = Calendar.getInstance();
			c.setTimeInMillis(timestamp.getTime());
			return c.get(Calendar.MONTH) + 1;
		}
		return 0;
	}

	public static int getYear(Timestamp timestamp) {
		if (timestamp != null) {
			Calendar c = Calendar.getInstance();
			c.setTimeInMillis(timestamp.getTime());
			return c.get(Calendar.YEAR);
		}
		return 0;
	}

//	public static void main(String[] args) throws WalletException {
//		Timestamp timestamp = getCurrentGmtTimestamp();
//		System.out.println(timestamp);
//		timestamp = addMinutesToTimestamp(timestamp, 30*60000);
//		System.out.println(timestamp);
//	}
}
