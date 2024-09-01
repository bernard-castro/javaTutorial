package com.ge;

public class PrimeNumber02 {

    /**
     * @param args
     */
    public static void main(String[] args) {
        int num = 36;
        System.out.println(isPrimeNum(num));
    }

    private static boolean isPrimeNum(int x) {
        if (x <= 1) {
            return false;
        }
        int s = (int) Math.sqrt(x);
        for (int i = 2; i <= s; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }
}
