package dateandtime;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;

public class LocalDateTimeEx {

    private static final DateTimeFormatter formatDateHourZeroMinutesZeroSeconds = DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:00:00");
    private static final DateTimeFormatter formatDateTime = DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:00:00");

    public static void main(String[] args) {
        LocalDateTimeEx ldt = new LocalDateTimeEx();
        ldt.tracer();
//        ldt.exampleTelemetry();
//        ldt.exampleTracer();
    }

    private void tracer() {
        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println("localDateTime: " + localDateTime);
        localDateTime = localDateTime.plus(-1, ChronoUnit.HOURS);
        System.out.println("localDateTime: " + localDateTime);
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.of("UTC"));
        String endDateTime = zonedDateTime.format(formatDateHourZeroMinutesZeroSeconds);
        System.out.println("endDateTime: " + endDateTime);
    }

    private void exampleTelemetry() {
        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println("localDateTime: " + localDateTime);
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.of("UTC"));
        String endDateTime = zonedDateTime.format(formatDateHourZeroMinutesZeroSeconds);
        System.out.println("endDateTime: " + endDateTime);

        localDateTime = localDateTime.plus(-1, ChronoUnit.HOURS);
        System.out.println("localDateTime: " + localDateTime);
        zonedDateTime = localDateTime.atZone(ZoneId.of("UTC"));
        String startDateTime = zonedDateTime.format(formatDateHourZeroMinutesZeroSeconds);
        System.out.println("startDateTime: " + startDateTime);
        System.out.println("\n");

        LocalDateTime localDateTime2 = LocalDateTime.now(ZoneId.of("UTC"));
        System.out.println("localDateTime2: " + localDateTime2);
        localDateTime2 = localDateTime2.plusHours(-4);
        System.out.println("localDateTime2: " + localDateTime2);
        ZonedDateTime zonedDateTime2 = localDateTime2.atZone(ZoneId.of("UTC"));
        String dateTime2 = zonedDateTime2.format(formatDateHourZeroMinutesZeroSeconds);
        System.out.println("dateTime2: " + dateTime2);
    }

    private void exampleTracer() {
        //2018-05-25T18:50:52Z
//        LocalDateTime localDateTime1 = LocalDateTime.now();
//        System.out.println("localDateTime1: " + localDateTime1);
//        LocalDateTime localDateTime2 = localDateTime1.minusDays(1);
//        System.out.println("localDateTime2: " + localDateTime2);
//
//        // Jump to 25 hours and 3 minutes into the future
//        LocalDateTime inTheFuture = localDateTime2.plusHours(24).plusMinutes(3);
//        System.out.println("inTheFuture: " + inTheFuture);
//
//        LocalDateTime localDateTime3 = LocalDateTime.now();
//        System.out.println("\nlocalDateTime3: " + localDateTime3);
//        LocalDateTime localDateTime4 = localDateTime3.minusHours(1);
//        System.out.println("localDateTime4: " + localDateTime4);
//
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SZ");
//        String formatterDateTime = localDateTime4.format(formatter);
//        System.out.println("formatterDateTime: " + formatterDateTime);


        LocalDateTime localDateTime5 = LocalDateTime.now();
        System.out.println("\nlocalDateTime5: " + localDateTime5);
        LocalDateTime localDateTime6 = LocalDateTime.now(ZoneOffset.UTC);
        System.out.println("localDateTime6: " + localDateTime6);
        LocalDateTime localDateTime7 = localDateTime6.minusHours(1);
        System.out.println("localDateTime7: " + localDateTime7);
        System.out.println(localDateTime7.getLong(ChronoField.MILLI_OF_SECOND));
        LocalDateTime localDateTime8 = localDateTime7.minusMinutes(localDateTime7.getMinute()).minusSeconds(localDateTime7.getSecond()).minus(localDateTime7.getLong(ChronoField.MILLI_OF_SECOND), ChronoField.MILLI_OF_SECOND.getBaseUnit());
        System.out.println("localDateTime8: " + localDateTime8);
//        LocalDateTime localDateTime8 = LocalDateTime.of(localDateTime6.getYear(), localDateTime6.getMonth(), localDateTime6.getDayOfMonth(), localDateTime6.getHour(), 0, 0, 0);
//        System.out.println("localDateTime8: " + localDateTime8);
    }

}
