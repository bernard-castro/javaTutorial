package com.java.review.paypal;

public class PowerOf2_1 {

    public static void main(String[] args) {
        int n = -1;
        if ((n & (n - 1)) == 0) {
            System.out.println(n + " is a power of 2");
        } else {
            System.out.println(n + " is NOT a power of 2");
        }
        if ((n > 0) && ((n & (n - 1)) == 0)) {
            System.out.println(n + " is a power of 2");
        } else {
            System.out.println(n + " is NOT a power of 2");
        }
    }
}
