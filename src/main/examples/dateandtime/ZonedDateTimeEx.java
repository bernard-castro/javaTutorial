package dateandtime;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;

public class ZonedDateTimeEx {

    public static void main(String[] args) {
        ZonedDateTime a = ZonedDateTime.now();
        System.out.println("a:"+a.toString());
        ZonedDateTime b = ZonedDateTime.now(ZoneId.of("Etc/UTC"));
        System.out.println("b:"+b.toString());
        Clock aClock = Clock.fixed(Instant.now(), ZoneId.of("Etc/UTC"));
        ZonedDateTime c = ZonedDateTime.now(aClock );
        System.out.println("c:"+c.toString());

        //String dateTimeText = "2018-09-20T03:13:32.921Z";
        String dateTimeText = b.toString();
        ZonedDateTime zdt = ZonedDateTime.parse(dateTimeText);
        System.out.println("zdt:"+zdt);
        System.out.println("Date.from(zdt.toInstant():"+Date.from(zdt.toInstant()));

    }
}
