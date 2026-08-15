package com.hackerrank.redolent.jun2026;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class DisplayBoolean {
    static void main(String[] args) {

        DisplayBoolean obj = new DisplayBoolean();
        obj.a();
        obj.b();
        obj.c();
        obj.d();
        obj.e();
    }

    void a() {
        /*
        String str = "kayak";
        boolean result =
                IntStream.range(0, str.length())
                        .anyMatch(i -> str.charAt(i) == str.charAt(str.length() - i - 1));
        System.out.println(result);
         */

        String str = "kayak";
        IntStream.range(0, str.length()).forEach(i -> System.out.print(str.charAt(i)));
        System.out.println();
        boolean result =
                IntStream.range(0, str.length())
                        .anyMatch(i -> {
                            int rLen = str.length() - i - 1;
                            boolean bool = str.charAt(i) == str.charAt(rLen);
                            System.out.printf("A: bool:%b, i:%d, rLen:%d, %s == %s\n", bool, i, rLen, str.charAt(i), str.charAt(rLen));
                            return bool;
                        });
        System.out.println("A: result: " + result + "\n");
    }

    void b() {
        /*
        String str = "kayak";
        boolean result =
                IntStream.range(0, str.length())
                        .anyMatch(i -> str.charAt(i) != str.charAt(str.length() - i - 1));
        System.out.println(result);
         */

        String str = "kayak";
        IntStream.range(0, str.length()).forEach(i -> System.out.print(str.charAt(i)));
        System.out.println();
        boolean result =
                IntStream.range(0, str.length())
                        .anyMatch(i -> {
                            int rLen = str.length() - i - 1;
                            boolean bool = str.charAt(i) != str.charAt(rLen);
                            System.out.printf("B: bool:%b, i:%d, rLen:%d, %s != %s\n", bool, i, rLen, str.charAt(i), str.charAt(rLen));
                            return bool;
                        });
        System.out.println("B: result: " + result + "\n");
    }

    void c() {
        /*
        String str = "kayak";
        boolean result =
                IntStream.range(0, str.length()/2)
                        .noneMatch(i -> str.charAt(i) != str.charAt(str.length() - i - 1));
        System.out.println(result);
         */

        String str = "kayak";
        IntStream.range(0, str.length() / 2).forEach(i -> System.out.print(str.charAt(i)));
        System.out.println();
        boolean result =
                IntStream.range(0, str.length() / 2)
                        .noneMatch(i -> {
                            int rLen = str.length() - i - 1;
                            boolean bool = str.charAt(i) != str.charAt(rLen);
                            System.out.printf("C: bool:%b, i:%d, rLen:%d, %s != %s\n", bool, i, rLen, str.charAt(i), str.charAt(rLen));
                            return bool;
                        });
        System.out.println("C: result: " + result + "\n");
    }

    void d() {
        /*
        String str = "kayak";
        boolean result =
                IntStream.range(0, str.length()/2)
                        .noneMatch(i -> str.charAt(i) == str.charAt(str.length() - i - 1));
        System.out.println(result);
         */

        String str = "kayak";
        IntStream.range(0, str.length() / 2).forEach(i -> System.out.print(str.charAt(i)));
        System.out.println();
        boolean result =
                IntStream.range(0, str.length() / 2)
                        .noneMatch(i -> {
                            int rLen = str.length() - i - 1;
                            boolean bool = str.charAt(i) == str.charAt(rLen);
                            System.out.printf("D: bool:%b, i:%d, rLen:%d, %s == %s\n", bool, i, rLen, str.charAt(i), str.charAt(rLen));
                            return bool;
                        });
        System.out.println("D: result: " + result + "\n");
    }

    void e() {
        /*
        String str = "kayak";
        boolean result =
                Stream.iterate(0, i -> i+1)
                        .limit(str.length())
                        .anyMatch(i -> str.charAt(i) == str.charAt(str.length() - i - 1));
        System.out.println(result);
         */

        String str = "kayak";
        Stream.iterate(0, i -> i + 1).limit(str.length()).forEach(i -> System.out.println("i: " + i + ": " + str.charAt(i)));
        System.out.println();
        boolean result =
                Stream.iterate(0, i -> i + 1).limit(str.length())
                        .anyMatch(i -> {
                            int rLen = str.length() - i - 1;
                            boolean bool = str.charAt(i) == str.charAt(rLen);
                            System.out.printf("E: bool:%b, i:%d, rLen:%d, %s == %s\n", bool, i, rLen, str.charAt(i), str.charAt(rLen));
                            return bool;
                        });
        System.out.println("E: result: " + result + "\n");
    }

}
