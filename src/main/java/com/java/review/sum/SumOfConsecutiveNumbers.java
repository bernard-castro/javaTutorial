package com.java.review.sum;

public class SumOfConsecutiveNumbers {
    public static void main(String[] args) {
        int firstNum = 1;
        int lastNum = 10;
        int numOfItems = (lastNum - firstNum) + 1;
        System.out.println(numOfItems);
        int sum = numOfItems * (firstNum + lastNum) / 2;
        System.out.println(sum);

        firstNum = 3;
        lastNum = 6;
        numOfItems = (lastNum - firstNum) + 1;
        System.out.println(numOfItems);
        sum = numOfItems * (firstNum + lastNum) / 2;
        System.out.println(sum);
    }
}
