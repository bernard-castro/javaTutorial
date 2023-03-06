package dateandtime;

import java.util.concurrent.TimeUnit;

public class ConvertMillisSecondsToReadableFormat {

	public static void main(String[] args) {
		// 44.5 seconds
		System.out.println(convertMillisSecondsToReadableFormat(59500));
		// 4 days 2 hrs 6 mins 20 secs 23 millis
		long days = 1000 * 60 * 60 * 24 * 4;
		long hrs = 1000 * 60 * 60 * 2;
		long mins = 1000 * 60 * 6;
		long secs = 1000 * 20;
		long millis = 23;
		System.out.println(convertMillisSecondsToReadableFormat(days + hrs + mins + secs + millis));
	}

	private static String convertMillisSecondsToReadableFormat(long milliSeconds) {
		/*
		 * 1 day is 1000 millis/sec * 60 sec/min * 60 min/hr * 24 = 86,400,000
		 */
		if (86400000 <= milliSeconds ) {
			return String.format("%d day/s and %02d:%02d:%02d.%03d", TimeUnit.MILLISECONDS.toDays(milliSeconds),
					TimeUnit.MILLISECONDS.toHours(milliSeconds)
							- TimeUnit.DAYS.toHours(TimeUnit.MILLISECONDS.toDays(milliSeconds)),
					TimeUnit.MILLISECONDS.toMinutes(milliSeconds)
							- TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(milliSeconds)),
					TimeUnit.MILLISECONDS.toSeconds(milliSeconds)
							- TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(milliSeconds)),
					milliSeconds % 1000);
		} else {
			return String.format("%02d:%02d:%02d.%03d", TimeUnit.MILLISECONDS.toHours(milliSeconds),
					TimeUnit.MILLISECONDS.toMinutes(milliSeconds)
							- TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(milliSeconds)),
					TimeUnit.MILLISECONDS.toSeconds(milliSeconds)
							- TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(milliSeconds)),
					milliSeconds % 1000);
		}
	}

}
