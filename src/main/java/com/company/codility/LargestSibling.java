package com.company.codility;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

class LargestSibling {

    // MY ANSWER
    public int solution1(int N) {

        String nStr = String.valueOf(N);
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < nStr.length(); i++) {
            list.add(Integer.valueOf(Character.toString(nStr.charAt(i))));
        }
        Collections.sort(list, (n1, n2) -> n2.compareTo(n1));
        System.out.println(list);

        String resultStr = list.stream().map(n -> Integer.toString(n)).collect(Collectors.joining());
        System.out.println("resultStr: " + resultStr);
        int intResult = -1;
        try {
            intResult = Integer.parseInt(resultStr);
        } catch (NumberFormatException e) {
            return -1;
        }
        System.out.println("intResult: " + intResult);
        if (intResult > 100000000) {
            return -1;
        }
        return intResult;

    }

    // 1 millisecond = 1 nanoseconds
    public int solution2(int N) {

        String nStr = String.valueOf(N);
        List<String> list = new ArrayList<>();
        for (int i = 0; i < nStr.length(); i++) {
            list.add(Character.toString(nStr.charAt(i)));
        }
        Collections.sort(list, (n1, n2) -> n2.compareTo(n1));
        System.out.println(list);

        String resultStr = String.join("", list);
        System.out.println("resultStr: " + resultStr);
        int intResult = -1;
        try {
            intResult = Integer.parseInt(resultStr);
        } catch (NumberFormatException e) {
            return -1;
        }
        System.out.println("intResult: " + intResult);
        if (intResult > 100000000) {
            return -1;
        }
        return intResult;

    }

    // BEST SOLUTION = almost 0 nanoseconds
    public int solution3(int N) {

        List<Integer> list = new ArrayList<>();

        while (N > 0) {
            int mod = N % 10;
            list.add(mod);
            N = N / 10;
        }
        Collections.sort(list, (n1, n2) -> n2.compareTo(n1));
        System.out.println(list);

        long mult = 1;
        long newN = 0;
        int listInt;
        long prod;
        // [8, 7, 6, 4, 4, 3, 1, 1]
        for (int i = list.size() - 1; i >= 0; i--) {
            listInt = list.get(i);
            prod = mult * listInt;
            newN += prod;
            mult *= 10;
        }

        System.out.println("newN: " + newN);
        if (newN > 100000000) {
            return -1;
        }
        return (int) newN;

    }

    public static void main(String[] args) {
        LargestSibling test = new LargestSibling();
        int N = 11483647;
        //int N = 1147483647;
        //int N = 2147483647;

//		System.out.println("\nTesting Solution 1");
//		LocalTime start = LocalTime.now();
//		System.out.println(test.solution1(N));
//		LocalTime end = LocalTime.now();
//		long diff = end.getNano() - start.getNano();
//		System.out.println("solution 1 took: " + diff);

//		System.out.println("\nTesting Solution 2");
//		LocalTime start = LocalTime.now();
//		System.out.println(test.solution2(N));
//		LocalTime end = LocalTime.now();
//		long diff = end.getNano() - start.getNano();
//		System.out.println("solution 2 took: " + diff);

        System.out.println("\nTesting Solution 3");
        LocalTime start = LocalTime.now();
        System.out.println(test.solution3(N));
        LocalTime end = LocalTime.now();
        long diff = end.getNano() - start.getNano();
        System.out.println("solution 3 took: " + diff);
    }
}
