package time;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class ClearMilliSeconds {

    public static void main(String[] args) {

        long yourmilliseconds = 1274883865399L;
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd,yyyy HH:mm");
        Calendar c = Calendar.getInstance();

        Date resultdate = new Date(yourmilliseconds);
        System.out.println(resultdate);
        c.set(Calendar.MILLISECOND, 0);
        resultdate.setTime(c.getTimeInMillis());
        System.out.println(sdf.format(resultdate));
    }
}