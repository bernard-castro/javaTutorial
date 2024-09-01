package time;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;


public class UtcTime {

    private static TimeZone utc = TimeZone.getTimeZone("UTC");

    public static void main(String[] args) {
        // NOT WORKING
        Calendar calendar = Calendar.getInstance();
        Date currentTimestamp = calendar.getTime();
        System.out.println("currentTimestamp: " + currentTimestamp);
        Date utcTime = getFinalTime(currentTimestamp);
        System.out.println("utcTime: " + utcTime);
    }

    public static Date getFinalTime(Date utcTime) {

        Calendar calendar = Calendar.getInstance(utc);

        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        df.setTimeZone(utc);
        Date finalTime = null;

        try
        {
            finalTime = df.parse(df.format(utcTime));            
        } catch (ParseException e)
        {
            e.printStackTrace();
        }

        calendar.setTime(finalTime);

        return calendar.getTime();
    }
}
