package com.algoexpert.easy;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/*
Two Number Sum

Write a function that takes in a non-empty array of distinct integers and an integer representing a target sum. If any two numbers in the
input array sum up to the target sum, the function should return them in an array, in any order. If no two numbers sum up to the target
sum, the function should return an empty array.

Note that the target sum has to be obtained by summing two different integers in the array; you can't add a single integer to itself in order
to obtain the target sum.

You can assume that there will be at most one pair of numbers summing up to the target sum.

Sample Input
array = [3,5,-4,8,11,1,-1,6]
targetSum = 10

Sample Output
[-1,11] the numbers could be in reverse order
 */
public class TwoNumberSum {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(TwoNumberSum
                .twoNumberSum1(new int[]{3, 5, -4, 8, 11, 1, -1, 6},
                        10)));
        //[-1, 11]
        System.out.println(Arrays.toString(TwoNumberSum
                .twoNumberSum2(new int[]{3, 5, -4, 8, 11, 1, -1, 6},
                        10)));
    }

    public static int[] twoNumberSum1(int[] array, int targetSum) {
        Set<Integer> nums = new HashSet<>();
        for (int num : array) {
            int compliment = targetSum - num;
            if (nums.contains(compliment)) {
                return new int[]{num, compliment};
            }
            nums.add(num);
        }
        return new int[0];
    }

    public static int[] twoNumberSum2(int[] array, int targetSum) {
        Arrays.sort(array);
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            int currentSum = array[left] + array[right];
            if (currentSum == targetSum) {
                return new int[]{array[left], array[right]};
            } else if (currentSum < targetSum) {
                left++;
            } else if (currentSum > targetSum) {
                right--;
            }
        }
        return new int[0];
    }
}
