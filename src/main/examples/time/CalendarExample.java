package time;

import java.util.Calendar;
import java.util.Date;

public class CalendarExample {

    public static void main(String[] args) {
        Date balanceAsOf = Calendar.getInstance().getTime();
        System.out.println("balanceAsOf: " + balanceAsOf);
    }
}
