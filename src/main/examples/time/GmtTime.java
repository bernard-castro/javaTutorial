package time;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

import org.apache.commons.lang.StringUtils;


public class GmtTime {

    private static TimeZone gmt = TimeZone.getTimeZone("GMT");

    /**
     * @param args
     */
    public static void main(String[] args) {
        Date pstDate = new Date();
        System.out.println(pstDate);
        Date gmtDate = getCurrentGmtTime1();
        System.out.println(gmtDate);
    }

    public static Date getCurrentGmtTime1() {

        Calendar c2 = Calendar.getInstance(gmt);
        String formatPattern = "yyyyMMddHHmmssSSS";
        String dateStr = "" + c2.get(Calendar.YEAR)
                + StringUtils.leftPad(String.valueOf(c2.get(Calendar.MONTH) + 1), 2, '0')
                + StringUtils.leftPad(String.valueOf(c2.get(Calendar.DAY_OF_MONTH)), 2, '0')
                + StringUtils.leftPad(String.valueOf(c2.get(Calendar.HOUR_OF_DAY)), 2, '0')
                + StringUtils.leftPad(String.valueOf(c2.get(Calendar.MINUTE)), 2, '0')
                + StringUtils.leftPad(String.valueOf(c2.get(Calendar.SECOND)), 2, '0')
                + StringUtils.leftPad(String.valueOf(c2.get(Calendar.MILLISECOND)), '0');

        Date date = convertStrToDate(dateStr, formatPattern);
        return date;
    }

    private static Date convertStrToDate(String dateStr, String formatPattern) {
        SimpleDateFormat sdf = new SimpleDateFormat(formatPattern);
        Date date = null;
        try {
            date = sdf.parse(dateStr);
        } catch (ParseException pe) {
            System.out.println(pe.getMessage());
            pe.printStackTrace();
        }
        return date;
    }

}
