package com.algoexpert.easy;

import java.util.Arrays;

/*
Sorted Squared Array

Write a function that takes in a non-empty array of integers that are sorted in ascending order and returns a new array of the same length
with the squares of the original integers also sorted in ascending order.

Sample Input
array=[1,2,3,5,6,8,9]

Sample Output
[1,4,9,25,36,64,81]
 */
public class SortedSquaredArray {
    public static void main(String[] args) {
        int[] input = new int[]{1, 2, 3, 5, 6, 8, 9};
        System.out.println(Arrays.toString(input));
        System.out.println("sortedSquaredArray1: " +
                Arrays.toString(
                        new SortedSquaredArray().sortedSquaredArray1(input)
                )
        );
        input = new int[]{-4, -1, 2, 3, 4};
        System.out.println();
        System.out.println(Arrays.toString(input));
        System.out.println("sortedSquaredArray1: " +
                Arrays.toString(
                        new SortedSquaredArray().sortedSquaredArray1(input)
                )
        );

        input = new int[]{1, 2, 3, 5, 6, 8, 9};
        System.out.println(Arrays.toString(input));
        System.out.println("sortedSquaredArray2: " +
                Arrays.toString(
                        new SortedSquaredArray().sortedSquaredArray2(input)
                )
        );
        input = new int[]{-4, -1, 2, 3, 4};
        System.out.println();
        System.out.println(Arrays.toString(input));
        System.out.println("sortedSquaredArray2: " +
                Arrays.toString(
                        new SortedSquaredArray().sortedSquaredArray2(input)
                )
        );
        input = new int[]{-4, -3, -2, -1, 1, 2, 3, 4};
        System.out.println();
        System.out.println(Arrays.toString(input));
        System.out.println("sortedSquaredArray2: " +
                Arrays.toString(
                        new SortedSquaredArray().sortedSquaredArray2(input)
                )
        );
    }

    public int[] sortedSquaredArray1(int[] array) {
        int[] squares = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            squares[i] = array[i] * array[i];
        }
        Arrays.sort(squares); // not sure why is this necessary
        return squares;
    }

    public int[] sortedSquaredArray2(int[] array) {
        int len = array.length;
        int[] squares = new int[len];
        int leftIdx = 0;
        int rightIdx = len - 1;

        for (int i = len - 1; i >= 0; i--) {
            int leftIdxValue = Math.abs(array[leftIdx]);
            int rightIdxValue = Math.abs(array[rightIdx]);
            if (leftIdxValue < rightIdxValue) {
                squares[i] = rightIdxValue * rightIdxValue;
                rightIdx--;
            } else {
                squares[i] = leftIdxValue * leftIdxValue;
                leftIdx++;
//            } else if (leftIdxValue > rightIdxValue) {
//                squares[i] = leftIdxValue * leftIdxValue;
//                leftIdx++;
//            } else {
//                if (i > 1) {
//                    squares[i] = rightIdxValue * rightIdxValue;
//                    squares[i - 1] = leftIdxValue * leftIdxValue;
//                    rightIdx--;
//                    leftIdx++;
//                    i--;
//                } else {
//                    squares[i] = rightIdxValue * rightIdxValue;
//                }
            }
        }
        return squares;
    }

    public int[] sortedSquaredArrayArgo(int[] array) {
        int[] sortedSquares = new int[array.length];
        int smallerValueIdx = 0;
        int largerValueIdx = array.length - 1;
        for (int idx = array.length - 1; idx >= 0; idx--) {
            int smallerValue = array[smallerValueIdx];
            int largerValue = array[largerValueIdx];
            if (Math.abs(smallerValue) > Math.abs(largerValue)) {
                sortedSquares[idx] = smallerValue * smallerValue;
                smallerValueIdx++;
            } else {
                sortedSquares[idx] = largerValue * largerValue;
                largerValueIdx++;
            }
        }
        return sortedSquares;
    }
}
