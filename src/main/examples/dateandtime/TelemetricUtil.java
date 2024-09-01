/**
 * Copyright 2015 Apple, Inc
 * Apple Internal Use Only
 **/


package dateandtime;


import static dateandtime.ServiceConstants.DATE_TIME_FORMAT;
import static dateandtime.ServiceConstants.DATE_TIME_ZONE;
import static org.apache.commons.lang3.StringUtils.isBlank;

import java.text.ParseException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;



/**
 * Telemetric Util class
 */
public class TelemetricUtil {

    private static final DateTimeFormatter formatDateTime = DateTimeFormatter.ofPattern(DATE_TIME_FORMAT);

    public static void main(String[] args) throws ParseException {
    	List<Pair<String, String>> segmentedDates = getAllSegmentedDates("2018-06-01T00:00:00Z", "2018-06-10T00:00:00Z", "PST", 1);
		System.out.println("segmentedDates: " + segmentedDates);
		for (Pair<String, String> segment : segmentedDates) {
			System.out.println("segment: " + segment);
		}
    }

    public static List<Pair<String, String>> getAllSegmentedDates(final String startDateTZ, final String endDateTZ, final String timeZone, final int incrementDays ) throws ParseException {
        final Instant startInstant = getInstant(startDateTZ);
        final ZoneId zoneId = ZoneId.of(timeZone, ZoneId.SHORT_IDS);
        final ZonedDateTime tzStartDate = startInstant.atZone(zoneId);

        final Instant endInstant = getInstant(endDateTZ);
        final ZonedDateTime tzEndDate = endInstant.atZone(zoneId);
        final List<Pair<String, String>> dateList = new ArrayList();

        ZonedDateTime currentDate = tzStartDate;

        while (!currentDate.isAfter(tzEndDate)) {
            ZonedDateTime rightDate = currentDate.plus(incrementDays, ChronoUnit.DAYS);
            Pair<String, String> datePair = new ImmutablePair(currentDate.withZoneSameInstant(ZoneId.of(DATE_TIME_ZONE)).format(formatDateTime),
                    rightDate.minus(1, ChronoUnit.SECONDS).withZoneSameInstant(ZoneId.of(DATE_TIME_ZONE)).format(formatDateTime));
            dateList.add(datePair);
            currentDate = rightDate;
        }
        return dateList;
    }

    public static Instant getInstant(String gmtDate){
        if (isBlank(gmtDate)) {
            throw new IllegalArgumentException("gmtDate is null or empty");
        }
        String date = gmtDate.substring(0,10);
        String hour = gmtDate.substring(11,19);
        return Instant.parse(date+'T'+hour+'Z');
    }

}
