package com.others.versioncomparison.version16;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class LocalTimeDayPeriodSupportTest {

    @Test
    void test() {
        LocalTime date = LocalTime.parse("15:25:08.690791");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h B");
        assertEquals("3 in the afternoon", date.format(formatter));
    }

}
