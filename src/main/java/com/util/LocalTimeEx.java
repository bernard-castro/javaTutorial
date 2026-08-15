package com.util;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class LocalTimeEx {
    static void main() {
        LocalTime localTimeNow = LocalTime.now();
        System.out.println("localTimeNow: " + localTimeNow);
        LocalTime localTimeParsed = LocalTime.parse("12:30:45", DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.println("localTimeParsed: " + localTimeParsed);
    }
}
