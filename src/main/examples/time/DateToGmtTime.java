package time;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class DateToGmtTime {

    private static TimeZone gmt = TimeZone.getTimeZone("GMT");

    public static void main(String[] args) {
        Date pstDate = new Date();
        System.out.println(pstDate);
        Date gmtDate = adjustDateToGmt(pstDate);
        System.out.println(gmtDate);
        System.out.println(pstDate.compareTo(gmtDate));
        System.out.println(gmtDate.compareTo(pstDate));
        System.out.println(pstDate.compareTo(pstDate));
    }

    public static Date adjustDateToGmt(Date date) {
        String formatPattern = "yyyy-MM-dd HH:mm:ss.SSS";
        SimpleDateFormat sdf = new SimpleDateFormat(formatPattern);
        sdf.setTimeZone(gmt);
        String dateStr = sdf.format(date);

        Date gmtDate = convertStrToDate(dateStr, formatPattern);
        return gmtDate;
    }

    private static Date convertStrToDate(String dateStr, String formatPattern) {
        SimpleDateFormat sdf = new SimpleDateFormat(formatPattern);
        Calendar calendar = new GregorianCalendar(gmt);
        try {
            Date date = sdf.parse(dateStr);
            calendar.setTime(date);
        } catch (ParseException pe) {
            System.out.println(pe.getMessage());
            pe.printStackTrace();
        }
        return calendar.getTime();
    }

}
