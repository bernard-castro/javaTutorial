package com.company.hackerrank.java.advanced;

import static java.lang.System.in;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

class Prime {

    public void checkPrime(int... nums) {
        String returnStr = "";
        for (int num : nums) {
            if (num < 2) {
            } else if (num == 2 || num == 3) {
                returnStr += num + " ";
            } else if ((num * num - 1) % 24 == 0) {
                returnStr += num + " ";
            } else {
            }
        }
        System.out.println(returnStr.trim());
    }

//    public void checkPrime(int... nums) {
//        String returnStr = "";
//        for (int num : nums) {
//            if (BigInteger.valueOf(num).isProbablePrime(1)) {
//                returnStr += num + " ";
//            }
//        }
//        System.out.println(returnStr.trim());
//    }
}

public class PrimeChecker {

    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(in));
            int n1 = Integer.parseInt(br.readLine());
            int n2 = Integer.parseInt(br.readLine());
            int n3 = Integer.parseInt(br.readLine());
            int n4 = Integer.parseInt(br.readLine());
            int n5 = Integer.parseInt(br.readLine());

//            int n1 = 2;
//            int n2 = 1;
//            int n3 = 3;
//            int n4 = 4;
//            int n5 = 5;

            Prime ob = new Prime();
            ob.checkPrime(n1);
            ob.checkPrime(n1, n2);
            ob.checkPrime(n1, n2, n3);
            ob.checkPrime(n1, n2, n3, n4, n5);
            Method[] methods = Prime.class.getDeclaredMethods();
            Set<String> set = new HashSet<>();
            boolean overload = false;
            for (int i = 0; i < methods.length; i++) {
                if (set.contains(methods[i].getName())) {
                    overload = true;
                    break;
                }
                set.add(methods[i].getName());

            }
            if (overload) {
                throw new Exception("Overloading not allowed");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

}//end of Solution
