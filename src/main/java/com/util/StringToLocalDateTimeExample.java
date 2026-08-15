package com.util;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class StringToLocalDateTimeExample {
    static void main(String[] args) {
        LocalDateTime date1 = LocalDateTime.parse("2026-07-27T13:45:11.123");
        System.out.println("date1: " + date1);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
        LocalDateTime date2 = LocalDateTime.parse("2026-07-27 13:45:11.123", formatter);
        System.out.println("date2: " + date2);

        String isoString = "026-07-27T13:45:11.123Z";
        // No formatter needed for standard ISO 8601 strings
        Instant instant = Instant.parse(isoString);
        //Instant instant = Instant.now();

        // 1. Using the system's default time zone
        LocalDateTime localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        System.out.println("localDateTime:\t" + localDateTime);
        // 2. Or using a specific time zone (e.g., America/New_York)
        LocalDateTime nyDateTime = LocalDateTime.ofInstant(instant, ZoneId.of("America/New_York"));
        System.out.println("nyDateTime:\t\t" + nyDateTime);
        // 3. Or keeping it strictly in UTC
        LocalDateTime utcDateTime = LocalDateTime.ofInstant(instant, ZoneId.of("UTC"));
        System.out.println("utcDateTime:\t" + utcDateTime);
    }
}