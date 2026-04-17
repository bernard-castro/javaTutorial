package com.others.sorting;

import java.util.Arrays;

public class BubbleSort {

    public static int[] sort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{5, 4, 3, 2, 1};
        System.out.println("arr: " + Arrays.toString(arr));
        System.out.println("arr: " + Arrays.toString(BubbleSort.sort(arr)));
    }
}
