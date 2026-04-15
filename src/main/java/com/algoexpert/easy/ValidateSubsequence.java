package com.algoexpert.easy;

import java.util.List;

/*
Validate Subsequence

Given two non-empty arrays of integers, write a function that determines whether the second array is a subsequence of the first one.

A subsequence of an array is a set of numbers that aren't necessarily adjacent in the array but that are in the same order as they appear in
the array. For instance, the numbers [1,3,4] from a subsequence of the array [1,2,3,4], and so do the numbers [2,4].
Note that a single number is an array and the array itself are both valid subsequence of the array.

Sample Input
array = [5,1,22,25,6,-1,8,10]
sequence = [1,6,-1,10]

Sample Output
true
 */
public class ValidateSubsequence {
    public static void main(String[] args) {
        System.out.println(ValidateSubsequence.isValidSubsequence(
                List.of(5, 1, 22, 25, 6, -1, 8, 10),
                List.of(1, 6, -1, 10)));
    }

    public static boolean isValidSubsequence(
            List<Integer> array, List<Integer> sequence
    ) {
        int s = 0;
        int a = 0;
        int count = 0;
        while (s < sequence.size() && a < array.size()) {
            if (sequence.get(s).intValue() == array.get(a).intValue()) {
                count++;
                s++;
            }
            a++;
        }
//        return count == sequence.size();
        return s == sequence.size();
    }
}
