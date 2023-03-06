package time;

import java.util.Date;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import org.joda.time.format.ISODateTimeFormat;


public class TimeZoneFormatExample {

    protected static final DateTimeFormatter ISO_8601_NO_MILLIS_FORMATTER = ISODateTimeFormat.dateTimeNoMillis();
    protected static final DateTimeFormatter ISO_8601_FORMATTER = DateTimeFormat.forPattern("yyyy-MM-dd'T'hh:mm:ssZZ");
    protected static final DateTimeFormatter ISO_8601_FORMATTER_ZULU = DateTimeFormat.forPattern("yyyy-MM-dd'T'hh:mm:ss'Z'");
    public static void main(String[] args) {
   
        DateTime now  = new DateTime();
        System.out.println("1now: " + now);
        System.out.println("ISO_8601_NO_MILLIS_FORMATTER: " + ISO_8601_NO_MILLIS_FORMATTER.print(now));
        System.out.println("ISO_8601_FORMATTER     : " + ISO_8601_FORMATTER.print(now));
        System.out.println("ISO_8601_FORMATTER_ZULU: " + ISO_8601_FORMATTER_ZULU.print(now));
        now = new DateTime().withZone(DateTimeZone.UTC);
        System.out.println("2now: " + now);
        long l = System.currentTimeMillis();
        System.out.println("l: " + l);
        now = new DateTime(l/1000*1000);
        System.out.println("3now: " + now);
        
        Date now2  = new Date();
        System.out.println("4now2: " + now2);
        long l2 = System.currentTimeMillis();
        System.out.println("l2: " + l2);
        now2 = new Date(l2/1000*1000);
        System.out.println("5now2: " + now2);
        
    }
  }
