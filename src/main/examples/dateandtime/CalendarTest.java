package dateandtime;

import java.util.Calendar;

public class CalendarTest {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
      	Calendar calNow = Calendar.getInstance();
      	System.out.println("calNow Year: " + calNow.get(Calendar.YEAR));
      	System.out.println("calNow Month: " + calNow.get(Calendar.MONTH));
      	System.out.println("calNow Day: " + calNow.get(Calendar.DAY_OF_MONTH));
      	System.out.println("calNow Hour: " + calNow.get(Calendar.HOUR_OF_DAY));
      	System.out.println("calNow Min: " + calNow.get(Calendar.MINUTE));
      	System.out.println("calNow Sec: " + calNow.get(Calendar.SECOND));
      	System.out.println("calNow MSec: " + calNow.get(Calendar.MILLISECOND));
      	calNow.set(Calendar.HOUR_OF_DAY, 0);
      	calNow.set(Calendar.MINUTE, 0);
      	calNow.set(Calendar.SECOND, 0);
      	calNow.set(Calendar.MILLISECOND, 0);
      	System.out.println("calNow Year: " + calNow.get(Calendar.YEAR));
      	System.out.println("calNow Month: " + calNow.get(Calendar.MONTH));
      	System.out.println("calNow Day: " + calNow.get(Calendar.DAY_OF_MONTH));
      	System.out.println("calNow Hour: " + calNow.get(Calendar.HOUR_OF_DAY));
      	System.out.println("calNow Min: " + calNow.get(Calendar.MINUTE));
      	System.out.println("calNow Sec: " + calNow.get(Calendar.SECOND));
      	System.out.println("calNow MSec: " + calNow.get(Calendar.MILLISECOND));

      	Calendar calEndDate = Calendar.getInstance();
      	calEndDate.set(2009, 04, 26);
      	System.out.println("calEndDate Year: " + calEndDate.get(Calendar.YEAR));
      	System.out.println("calEndDate Month: " + calEndDate.get(Calendar.MONTH));
      	System.out.println("calEndDate Day: " + calEndDate.get(Calendar.DAY_OF_MONTH));
      	System.out.println("calEndDate Hour: " + calEndDate.get(Calendar.HOUR_OF_DAY));
      	System.out.println("calEndDate Min: " + calEndDate.get(Calendar.MINUTE));
      	System.out.println("calEndDate Sec: " + calEndDate.get(Calendar.SECOND));
      	System.out.println("calEndDate MSec: " + calEndDate.get(Calendar.MILLISECOND));
      	calEndDate.set(Calendar.HOUR_OF_DAY, 0);
      	calEndDate.set(Calendar.MINUTE, 0);
      	calEndDate.set(Calendar.SECOND, 0);
      	calEndDate.set(Calendar.MILLISECOND, 0);

      	System.out.println("calNow.getTimeInMillis(): " + calNow.getTimeInMillis());
      	System.out.println("calEndDate.getTimeInMillis(): " + calEndDate.getTimeInMillis());

      	if (calEndDate.getTimeInMillis() <= calNow.getTimeInMillis()) {
          	System.out.println("EXPIRED");
      	}

      	System.out.println("YEAR TODAY: " + Calendar.getInstance().get(Calendar.YEAR));

	}

}
