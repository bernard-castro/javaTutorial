package com.hackerrank.datastructures.easy;

import java.util.Scanner;

public class Arrays2D {

    public static void main(String[] args) {
        int inRow = 6;
        int inCol = 6;
//        Scanner in = new Scanner(System.in);
//        int arr[][] = new int[inRow][inCol];
//        for (int r = 0; r < inRow; r++) {
//            for (int c = 0; c < inCol; c++) {
//                arr[r][c] = in.nextInt();
//            }
//        }
        int arr[][] = new int[][]{
                {
                        1, 1, 1, 0, 0, 0
                }, {
                        0, 1, 0, 0, 0, 0
                }, {
                        1, 1, 1, 0, 0, 0
                }, {
                        0, 0, 2, 4, 4, 0
                }, {
                        0, 0, 0, 2, 0, 0
                }, {
                        0, 0, 1, 2, 4, 0
                }
        };

        int maxSum = -9 * 7;
        int hgSum = 0;

        for (int row = 0; row <= inRow - 3; row++) {
            for (int col = 0; col <= inCol - 3; col++) {
                hgSum = 0;
                // top
                hgSum += arr[row][col] + arr[row][col + 1] + arr[row][col + 2];
                //mid
                hgSum += arr[row + 1][col + 1];
                //bottom
                hgSum += arr[row + 2][col] + arr[row + 2][col + 1] + arr[row + 2][col + 2];
                if (hgSum > maxSum) {
                    maxSum = hgSum;
                }
            }
        }
        System.out.print(maxSum);
    }
}
