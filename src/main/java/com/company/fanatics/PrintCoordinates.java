package com.company.fanatics;

/*
 * Click `Run` to execute the snippet below!
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * To execute Java, please define "static void main" on a class
 * named Solution.
 *
 * If you need more classes, simply define them inline.
 */

// Overview:
// Write a program, in any language, that will display an ASCII chart given the following data
// data = {(1,2), (2, 3), (3, 1), (4, 6), (5, 8)}.
// You should be able to print the surrounding components of the chart and then place an * where
// each data point is specified in the data set. You do not need to print the X and Y legends
// but that would be helpful. You are given the max x and max y but if you can calculate that
// it would be helpful.
//
//  Online auction graph display
//  x axis is time
//  y axis is price
//  Title item
//
//  Given a two-dimension array graph the price over time
//
//     +-----+-----+-----+-----+-----+-----+
//     +                             *     +
//     +                                   +
//     +                       *           +
//   $ +                                   +
//     +                                   +
//     +           *                       +
//     +     *                             +
//     +                 *                 +
//     +-----+-----+-----+-----+-----+-----+
//                   time
//
//   max x = 5
//   max y = 8
//   data = {(1,2), (2, 3), (3, 1), (4, 6), (5, 8)}

class PrintCoordinates {
    public static void main(String[] args) {
        List<int[]> list = new ArrayList<>();
        list.add(new int[]{1, 2});
        list.add(new int[]{2, 3});
        list.add(new int[]{3, 1});
        list.add(new int[]{4, 6});
        list.add(new int[]{5, 8});
        Collections.sort(list, (a, b) -> b[1] - a[1]);

        printLine(list.size(), Line.TOP_BOTTOM, -1);
        for (int c = 0; c < list.size(); c++) {
            int[] coordinates = list.get(c);
            int x = coordinates[0];
            printLine(list.size(), Line.POINT, coordinates[0] - 1);
            int lines = 0;
            if (c + 1 < list.size()) {
                lines = list.get(c)[1] - list.get(c + 1)[1] - 1;
            }
            for (int y = 0; y < lines; y++) {
                printLine(list.size(), Line.EMPTY, -1);
            }
        }
        printLine(list.size(), Line.TOP_BOTTOM, -1);
    }

    static void printLine(int max, Line line, int x) {
        String filler = "";
        String pt = "";

        StringBuilder border = new StringBuilder("+");
        if (Line.TOP_BOTTOM == line) {
            filler = "-----";
            pt = "+";
        } else if (Line.EMPTY == line) {
            filler = "     ";
            pt = " ";
        } else if (Line.POINT == line) {
            filler = "     ";
            pt = " ";
        }
        for (int i = 0; i < max + 1; i++) {
            border.append((filler));
            if (i == x) {
                border.append("*");
            } else {
                border.append(pt);
            }
        }
        if (Line.EMPTY == line || Line.POINT == line) {
            border.replace(border.length() - 1, border.length() - 0, "+").toString();
        }
        System.out.println(border);
    }

}

enum Line {
    TOP_BOTTOM, EMPTY, POINT
}
