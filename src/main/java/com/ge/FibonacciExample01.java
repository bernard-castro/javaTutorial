package com.ge;


public class FibonacciExample01 {

    public static void main(String[] args) {
        if (args == null || args.length <= 3) {
            System.err.println("Arguments should be minimum of 3 integers.");
        } else {
            for (String arg: args) {
                try {
                Integer.parseInt(arg);
                } catch (NumberFormatException e) {
                    System.err.println("Arguments should of type integer.");
                }
            }
        }
        if (isFibSeries(args)) {
            System.out.println("Input is a Fibonacci series.");
        } else {
            System.out.println("Input is NOT a Fibonacci series.");
        }
    }
    private static boolean isFibSeries(String[] args) {
        boolean isResult = true;
        for (int i = 2; i < args.length; i++) {
            if (Integer.parseInt(args[i-2]) + Integer.parseInt(args[i-1]) != Integer.parseInt(args[i])) {
                isResult = false;
                break;
            }
        }
        return isResult;
    }
}
