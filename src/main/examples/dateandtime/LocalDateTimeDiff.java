package dateandtime;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.temporal.ChronoUnit;

public class LocalDateTimeDiff {

	public static void main(String[] args) {

		LocalDateTime from = LocalDateTime.of(2020, Month.JUNE, 1, 20, 30);
		LocalDateTime to = LocalDateTime.of(2020, Month.JUNE, 2, 8, 0);
		long duration = from.until(to, ChronoUnit.MINUTES);
		System.out.println(String.format("\nduration:%s", duration));

	}

}
