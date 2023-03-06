package dateandtime;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

public class DST {

    public static void main(String[] args) {
        LocalDateTime localDateTimeUtc = LocalDateTime.now(ZoneOffset.UTC);
        System.out.println("localDateTimeUtc: " + localDateTimeUtc);
        LocalDateTime localDateTimeUtc2 = localDateTimeUtc.minusHours(1);
        System.out.println("localDateTimeUtc2: " + localDateTimeUtc2);
        
        ZonedDateTime t = ZonedDateTime.now();
        boolean isDst = t.getZone().getRules().isDaylightSavings(t.toInstant());
        System.out.println("isDst: " + isDst);

    }

}
