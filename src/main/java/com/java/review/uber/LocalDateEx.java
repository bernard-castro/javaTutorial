package com.java.review.uber;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.junit.Assert;
import org.junit.Test;

public class LocalDateEx {

    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        String dateString = "2026-03-27";
        LocalDate result = new LocalDateEx().convertToLocalDate(dateString);
        System.out.println("result: " + result);
    }

    LocalDate convertToLocalDate(String date) {
        LocalDate localDate = LocalDate.parse(date);
        System.out.println("localDate: " + localDate);
        return localDate;
    }

    String subtractDays(String date, long days) {
        LocalDate localDate = LocalDate.parse(date);
        LocalDate newLocalDate = localDate.minusDays(days);
        System.out.println("newLocalDate: " + newLocalDate);
        return newLocalDate.toString();
    }

    String addDays(String date, long days) {
        LocalDate localDate = LocalDate.parse(date);
        LocalDate newLocalDate = localDate.plusDays(days);
        System.out.println("newLocalDate: " + newLocalDate);
        return newLocalDate.toString();
    }

    @Test
    public void convertToLocalDate() {
        String dateString = "2026-03-28";
        Assert.assertEquals(dateString, convertToLocalDate(dateString).toString());
    }

    @Test
    public void subtractDays() {
        String dateString = "2026-03-28";
        String expectedString = "2026-03-26";
        Assert.assertEquals(expectedString, subtractDays(dateString, 2));
    }

    @Test
    public void addDays() {
        String dateString = "2026-03-28";
        String expectedString = "2026-04-01";
        Assert.assertEquals(expectedString, addDays(dateString, 4));
    }

}
