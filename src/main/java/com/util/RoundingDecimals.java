package com.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

public class RoundingDecimals {
    static void main() {
        //double d1 = 1.23556789;
        double d1 = 1.24500;
        System.out.println("d1: " + d1);
        System.out.println("Math.round(d1): " + Math.round(d1));
        DecimalFormat df = new DecimalFormat("0.00");
        double d2 = Double.parseDouble(df.format(d1)); // 1.25
        System.out.println("d2: " + d2);
        double d3 = new BigDecimal(d1).setScale(2, RoundingMode.UP).doubleValue(); // 1.25
        System.out.println("BigDecimal UP: " + d3);
        double d4 = new BigDecimal(d1).setScale(2, RoundingMode.DOWN).doubleValue(); // 1.24
        System.out.println("BigDecimal DOWN: " + d4);
        double d5 = new BigDecimal(d1).setScale(2, RoundingMode.CEILING).doubleValue(); // 1.25
        System.out.println("BigDecimal CEILING: " + d5);
        double d6 = new BigDecimal(d1).setScale(2, RoundingMode.FLOOR).doubleValue(); // 1.24
        System.out.println("BigDecimal FLOOR: " + d6);
        double d7 = new BigDecimal(d1).setScale(2, RoundingMode.HALF_UP).doubleValue(); // 1.25
        System.out.println("BigDecimal HALF_UP: " + d7);
    }

}
