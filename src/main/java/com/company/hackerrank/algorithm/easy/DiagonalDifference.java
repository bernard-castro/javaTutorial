package com.company.hackerrank.algorithm.easy;

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class DiagonalDifference {

    static int absDiff(int n, int[][] ar) {
        int lr = 0;
        for (int r = 0, c = 0; r < n; r++, c++) {
            lr += ar[r][c];
        }
        int rl = 0;
        for (int r = n - 1, c = 0; c < n; r--, c++) {
            rl += ar[r][c];
        }
        return Math.abs(lr - rl);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[][] ar = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                ar[r][c] = in.nextInt();
            }
        }
        int result = absDiff(n, ar);
        System.out.println(result);
        in.close();
    }
}
