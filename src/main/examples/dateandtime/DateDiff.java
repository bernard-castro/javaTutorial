package dateandtime;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateDiff {

    @SuppressWarnings("deprecation")
    static void main(String[] args) throws ParseException {
        Calendar today = Calendar.getInstance();
        Date d1 = new Date();
//		d1.setHours(0);
//		d1.setMinutes(0);
//		d1.setSeconds(0);
        System.out.println("d1: " + d1);
        Date d2 = convertToUtilDate("18-01-2011 00:00:00", "dd-MM-yyyy hh:mm:ss");
        System.out.println("d2: " + d2);
        int dayInMillis = 1000 * 60 * 60 * 24;
        System.out.println("dayInMillis: " + dayInMillis);
        double diffD = d1.getTime() - d2.getTime();
        diffD /= dayInMillis;
        double ceil = Math.ceil(Math.abs(diffD));
        long diff = Math.round(ceil);


        System.out.println("diffD: " + diffD + " is "
                + diff + " days old.");
    }

    public static Date convertToUtilDate(String date, String format)
            throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        Date utilDate = sdf.parse(date);
        return utilDate;
    }
}
