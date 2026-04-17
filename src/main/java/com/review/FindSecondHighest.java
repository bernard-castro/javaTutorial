package com.review;

import java.util.Arrays;

public class FindSecondHighest {

    public static void main(String[] args) {

        //int a[] = { 1, 2, 5, 6, 3, 2 };
        //int a[] = { 1, 2, 6};
        //int a[] = { 2, 1 };
        int[] a = {2, 1, 10, 6};
        // int result = getSecondLargest(a);
        int result = mySolution(a);
        System.out.println(result);
    }

    public static int getSecondLargest(int[] a) {
        Arrays.sort(a);
        return a[a.length - 2];
    }

    public static int mySolution(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        int max = 0;
        int second = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                second = max;
                max = arr[i];
            }
            if (arr[i] < max && arr[i] > second) {
                second = arr[i];
            }
        }
        return second;
    }
}
