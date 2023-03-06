package time;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class GMTtoPST {

	public static void main(String args[]) {
		DateFormat pstFormat = new SimpleDateFormat();
		DateFormat gmtFormat = new SimpleDateFormat();
		pstFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
		gmtFormat.setTimeZone(TimeZone.getTimeZone("PST"));

		Calendar c = Calendar.getInstance();

		c.set(2012, 0, 01, 12, 0, 0);
		c.setTimeZone(TimeZone.getTimeZone("GMT"));
		Date date = c.getTime();
		System.out.println("GMT Time: " + pstFormat.format(date));
		System.out.println("PST Time: " + gmtFormat.format(date));
		System.out.println("");

		c.set(2013, 07, 01, 12, 0, 0);
		c.setTimeZone(TimeZone.getTimeZone("GMT"));
		date = c.getTime();
		System.out.println("GMT Time: " + pstFormat.format(date));
		System.out.println("PST Time: " + gmtFormat.format(date));
		System.out.println("");

		long cTime = System.currentTimeMillis();
		Timestamp ts = new Timestamp(cTime);
		System.out.println("ts: " + ts);
		Date pstDate = convertGMTtoPSTDate(ts);
		System.out.println("pstDate: " + pstDate);
		System.out.println("ts: " + ts);
		Timestamp pstTimestamp = convertGMTtoPSTTimestamp(ts);
		System.out.println("pstTimestamp: " + pstTimestamp);
		System.out.println("");

		c.set(2013, 07, 01, 12, 0, 0);
		c.setTimeZone(TimeZone.getTimeZone("PST"));
		ts = new Timestamp(c.getTimeInMillis());
		System.out.println("ts: " + ts);
		pstDate = convertGMTtoPSTDate(ts);
		System.out.println("pstDate: " + pstDate);
		System.out.println("ts: " + ts);
		pstTimestamp = convertGMTtoPSTTimestamp(ts);
		System.out.println("pstTimestamp: " + pstTimestamp);
	}

	private static Date convertGMTtoPSTDate(Timestamp timestamp) {
		Date date = null;
		if (timestamp != null) {
			Calendar cT = Calendar.getInstance();
			cT.setTimeInMillis(timestamp.getTime());
			TimeZone gmtTime = TimeZone.getTimeZone("GMT");
			cT.setTimeZone(gmtTime);
			TimeZone pstTime = TimeZone.getTimeZone("PST");
			int offset = pstTime.getOffset(cT.getTime().getTime());
			long time = cT.getTimeInMillis() + offset;
			date = new Date(time);
		}
		return date;
	}

	private static Timestamp convertGMTtoPSTTimestamp(Timestamp timestamp) {
		Timestamp ts = null;
		if (timestamp != null) {
			Calendar cT = Calendar.getInstance();
			cT.setTimeInMillis(timestamp.getTime());
			TimeZone gmtTime = TimeZone.getTimeZone("GMT");
			cT.setTimeZone(gmtTime);
			TimeZone pstTime = TimeZone.getTimeZone("PST");
			int offset = pstTime.getOffset(cT.getTime().getTime());
			long time = cT.getTimeInMillis() + offset;
			ts = new Timestamp(time);
		}
		return ts;
	}
}