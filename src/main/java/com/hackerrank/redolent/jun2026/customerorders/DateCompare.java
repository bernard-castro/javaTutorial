package com.hackerrank.redolent.jun2026.customerorders;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

public class DateCompare {
    static void main() {
        Date date1 = new Date();
        Date date2 = new Date();
        Date date3 = new Date(date1.getTime());

        System.out.println(date1.equals(date2));
        System.out.println(date1.equals(date3));

        LocalDateTime localDateTime1 = date1.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        LocalDateTime localDateTime2 = date2.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        System.out.println(localDateTime1.equals(localDateTime2));
        LocalDateTime localDateTime3 = date3.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        System.out.println(localDateTime1.equals(localDateTime3));

    }
}
