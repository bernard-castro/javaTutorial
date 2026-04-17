package com.company.chase;

public class Problem1_FizzBuzz {

    public static void main(String[] args) {
        new Problem1_FizzBuzz().print();
    }

    public void print() {
        //Requirements: Output the numbers 1-100, with one number on every row.
        //  If the number is a multiple of 3 output an F instead of the number.
        //  If the number is a multiple of 5 output an B instead of the number.
        //  If the number is a multiple of 15 output an FB instead of the number.
        for (int i = 1; i <= 100; i++) {
            if (i % 15 == 0) {
                System.err.println("FB");
            } else if (i % 5 == 0) {
                System.err.println("B");
            } else if (i % 3 == 0) {
                System.err.println("F");
            } else {
                System.err.println(i);
            }
        }

    }
}
