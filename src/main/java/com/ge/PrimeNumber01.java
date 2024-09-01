package com.ge;

import java.util.ArrayList;
import java.util.List;

public class PrimeNumber01 {

    /**
     * @param args
     */
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<Integer>();
        int num = 28;
        for (int i = 2; i < num; i++) {
            if (isPrimeNum(i)) {
                list.add(i);
            }
        }
        System.out.println(list);
        int size = list.size();
        boolean found = false;
        int n1 = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        for (n1 = 0; n1 < size; n1++) {
            for (n2 = 0; n2 < size; n2++) {
                for (n3 = 0; n3 < size; n3++) {
                    for (n4 = 0; n4 < size; n4++) {
//                        System.out.println(list.get(n1) + " + " + list.get(n2) + " + "
//                                + list.get(n3) + " + " + list.get(n4));
                        int sum = list.get(n1) + list.get(n2) + list.get(n3) + list.get(n4);
                        //System.out.println(sum);
                        if (sum == num) {
                            found = true;
                            break;
                        } else if (sum > num) {
                            break;
                        }
                    }
                    if (found) {
                        break;
                    }
                }
                if (found) {
                    break;
                }
            }
            if (found) {
                break;
            }
        }
        if (found) {
            System.out.println(list.get(n1) + " + " + list.get(n2) + " + " + list.get(n3) + " + " + list.get(n4) + " = " + num);
        } else {
            System.out.println("null");
        }
    }

    private static boolean isPrimeNum(int num) {
        boolean isPrime = true;
        int s = (int) Math.sqrt(num);
        for (int i = 2; i <= s; i++) {
            if (num % i == 0) {
                isPrime = false;
            }
        }
        return isPrime;
    }
}
