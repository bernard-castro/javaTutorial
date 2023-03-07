package com.java.review.paypal;

public class PowerOf2_2 {

    public static void main(String args[]) {

        int[] numbers = {
                0, 1, 2, 6, 8
        };

        for (int num : numbers) {
            System.out.println(
                    "isPowerOfTwo1()-- is " + num + " power of two: " + isPowerOfTwo1(num));
            System.out.println(
                    "isPowerOfTwo2()-- is " + num + " power of two: " + isPowerOfTwo2(num));
            System.out.println(
                    "isPowerOfTwo3()-- is " + num + " power of two: " + isPowerOfTwo3(num));
            System.out.println("-----------------------------------------------------------");
        }

    }

    /*
     * checking if number is power of 2 using bit shift operator in java
     * e.g. 4 in binary format is "0000 0000 0000 0000 0000 0000 0000 0100";
     *                             1111 1111 1111 1111 1111 1111 1111 1011
     * and -4 is                  "1111 1111 1111 1111 1111 1111 1111 1100";
     * and 4&-4 will be           "0000 0000 0000 0000 0000 0000 0000 0100"

     * e.g. 16 in binary format is  "0000 0000 0000 0000 0000 0000 0001 0000";
     * and -16 is                   "1111 1111 1111 1111 1111 1111 1111 0000";
     * and 16&-16 will be           "0000 0000 0000 0000 0000 0000 0001 0000"
     */
    private static boolean isPowerOfTwo1(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("number: " + number);
        }
        if ((number & -number) == number) {
            return true;
        }
        return false;
    }

    /*
     * checking if number is power of 2 using brute force
     * starts with 1, multiplying with 2 it will eventually be same as original number
     */
    private static boolean isPowerOfTwo2(int number) {
        int square = 1;
        while (number >= square) {
            if (number == square) {
                return true;
            }
            square = square * 2;
        }
        return false;
    }

    /*
     * find if an integer number is power of 2 or not using bit shift operator
     *
     * e.g. 4 in binary format is "0000 0000 0000 0000 0000 0000 0000 0100";
     * and 4-1 is                 "0000 0000 0000 0000 0000 0000 0000 0011";
     * and 4&3 will be            "0000 0000 0000 0000 0000 0000 0000 0000"
     */

    private static boolean isPowerOfTwo3(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("number: " + number);
        }
        return ((number & (number - 1)) == 0);
    }

}
