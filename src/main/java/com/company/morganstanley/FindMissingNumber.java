package com.company.morganstanley;

import java.util.Arrays;
import java.util.List;

public class FindMissingNumber {
    static void main(String[] args) {
//        List<Integer> sampleList = Arrays.asList(0, 1, 2, 3, 4, 5);
//        int sampleListSum = 15; // 0,1,2,3,4,5 = sum is 15
//        int size = sampleList.size();
//        int first = 0;
//        int last = size - 1;
//        int sum = size * (first + last) / 2;
//        System.out.println("sum: " + sum);

        List<Integer> list = Arrays.asList(9, 1, 3, 5, 8, 6, 4, 2, 0);
        int firstNum = 0;
        int lastNum = list.size() + 1 - 1;
        System.out.println("lastNum: " + lastNum);
        int noOfItems = (lastNum - firstNum) + 1;
        System.out.println("noOfItems: " + noOfItems);
        int sum = noOfItems * (firstNum + lastNum) / 2;
        System.out.println("sum: " + sum);
        int sumOfList = list.stream().mapToInt(Integer::intValue).sum();
        System.out.println("sumOfList: " + sumOfList);
        int missingNumber = sum - sumOfList;
        System.out.println("missingNumber: " + missingNumber);
    }
}
