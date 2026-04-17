package com.company.ge.model;

import java.util.Arrays;

public class Calculator {

    public int overLappingArea(Rectangle r1, Rectangle r2) {

        Rectangle first;
        Rectangle second;

        if (!isOverLappingRectangles(r1, r2)) {
            return 0;
        }

        if (r1.SW.x < r2.SW.x) {
            first = r1;
            second = r2;
        } else {
            first = r2;
            second = r1;
        }

        int[] X = {first.NE.x, first.SW.x, second.NE.x, second.SW.x};
        int[] Y = {first.NE.y, first.SW.y, second.NE.y, second.SW.y};

        Arrays.sort(X);
        Arrays.sort(Y);

        int a = X[2] - X[1];
        int b = Y[2] - Y[1];

        return a * b;


    }

    private boolean isOverLappingRectangles(Rectangle first, Rectangle second) {
        if (second.SW.x > first.SW.x && second.SW.x < first.NE.x || second.SW.y > first.SW.y && second.SW.y < first.NE.y) {
            return true;
        }
        return false;
    }
}
