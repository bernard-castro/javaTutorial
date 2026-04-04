package com.java.review.uber;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateTimeEx {

    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        LocalDateTime date = LocalDateTime.parse("2026-07-27T00:00:00.000");
        System.out.println("date: " + date);
    }
}
