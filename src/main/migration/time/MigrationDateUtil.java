package time;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.ext.XLogger;
import org.slf4j.ext.XLoggerFactory;

public class MigrationDateUtil {

    private static XLogger logger = XLoggerFactory.getXLogger(MigrationDateUtil.class);

    private static final TimeZone utc = TimeZone.getTimeZone("UTC");

    private static final String formatPattern1 = "yyyy-MM-dd HH:mm:ss.SSS";
    private static final String formatPattern2 = "yyyy-MM-dd HH:mm:ss.SSSZ";

    public static Date getCurrentUtcTimestamp() {
        logger.entry();
        Calendar calendar = new GregorianCalendar();;
        Date currentTimestamp = calendar.getTime();
        logger.debug("getCurrentUtcTimestamp.currentTimestamp: {}", currentTimestamp);
        Date utcTimestamp = MigrationDateUtil.convertDateToUtc(currentTimestamp);
        logger.debug("getCurrentUtcTimestamp.utcTimestamp: {}", utcTimestamp);
        logger.exit();
        return utcTimestamp;
    }

    public static Date convertDateToUtc(Date date) {
        logger.entry();
        logger.debug("convertDateToUtc.date: {}", date);
        if (date == null) {
            return null;
        }
        DateFormat df = new SimpleDateFormat(formatPattern1);
        df.setTimeZone(utc);
        String dateStr = df.format(date);
        logger.debug("convertDateToUtc.dateStr: {}", dateStr);
//        dateStr += "+0000";
//        logger.debug("convertDateToUtc.dateStr: {}", dateStr);

        Date utcDate = MigrationDateUtil.convertStrToDate(dateStr, formatPattern1);
        logger.debug("convertDateToUtc.utcDate: {}", utcDate);
        logger.exit();
        return utcDate;
    }

    public static Date convertStrToDate(String dateStr, String formatPatternParam) {
        logger.entry();
        logger.debug("convertStrToDate.dateStr: {}", dateStr);
        logger.debug("convertStrToDate.formatPatternParam: {}", formatPatternParam);
        if (StringUtils.isBlank(dateStr) || StringUtils.isBlank(formatPatternParam)) {
            return null;
        }
        DateFormat df = new SimpleDateFormat(formatPatternParam);
        Date convertedDate = null;
        try {
            convertedDate = df.parse(dateStr);
        } catch (ParseException pe) {
            logger.error("convertStrToDate.pe: {}", pe);
            pe.printStackTrace();
            throw new RuntimeException(pe.getMessage());
        }
        logger.debug("convertStrToDate.convertedDate: {}", convertedDate);
        logger.exit();
        return convertedDate;
    }

    public static String convertDateToStr(Date date, String formatPatternParam) {
        logger.entry();
        logger.debug("convertDateToStr.date: {}", date);
        logger.debug("convertDateToStr.formatPatternParam: {}", formatPatternParam);
        if ((date == null) || StringUtils.isBlank(formatPatternParam)) {
            return null;
        }
        DateFormat df = new SimpleDateFormat(formatPatternParam);
        String dateStr = df.format(date);
        logger.debug("convertDateToStr.dateStr: {}", dateStr);

        logger.exit();
        return dateStr;
    }

    public static Date convertStrToUtcDate(String dateStr, String formatPatternParam) {
        logger.entry();
        logger.debug("convertStrToUtcDate.dateStr: {}", dateStr);
        logger.debug("convertStrToUtcDate.formatPatternParam: {}", formatPatternParam);
        if (StringUtils.isBlank(dateStr) || StringUtils.isBlank(formatPatternParam)) {
            return null;
        }
        DateFormat df = new SimpleDateFormat(formatPatternParam);
        Date inputDate = MigrationDateUtil.convertStrToDate(dateStr, formatPatternParam);
        df.setTimeZone(utc);
        Date convertedDate = null;

        String inputDateStr = df.format(inputDate);
        logger.debug("convertStrToUtcDate.inputDateStr: {}", inputDateStr);
//        if (formatPattern1.equals(formatPatternParam)) {
//            inputDateStr += "+0000";
//        }
//        logger.debug("convertStrToUtcDate.dateStr: {}", inputDateStr);

        convertedDate = MigrationDateUtil.convertStrToDate(inputDateStr, formatPattern1);
        logger.debug("convertStrToUtcDate.convertedDate: {}", convertedDate);
        logger.exit();
        return convertedDate;
    }

}
