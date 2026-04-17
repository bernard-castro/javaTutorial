package com.company.innova;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class SixOneSevenFour {
    // Kaprekar's constant
    int kaprekarConstant = 6174;

    public static void main(String[] args) {
        String number = String.format("%04d", new Random().nextInt(9999 - 1 + 1) + 1);
        System.out.println("number: " + number);
        int steps = new SixOneSevenFour().compute(number, 0);
        System.out.println("steps: " + steps);
    }

    int compute(String number, Integer steps) {
        if (number.length() != 4) {
            throw new RuntimeException("Must be 4 digits");
        }
        int numInt = Integer.valueOf(number);
        List<Integer> noList = List.of(0, 4, 8, 12, 16, 20, 24, 28, 32, 36);
        if (noList.contains(numInt)) {
            throw new RuntimeException("Digits cannot be identical.");
        }
        List<Integer> numList = new ArrayList<>();
        for (int i = 0; i < number.length(); i++) {
            numList.add(Integer.valueOf(String.valueOf(number.charAt(i))));
        }
        System.out.println("numList: " + numList);
        List<Integer> smallNumberList = numList.stream().sorted().collect(Collectors.toList());
        String smallIntStr = smallNumberList.stream().map(i -> i.toString()).collect(Collectors.joining());
        int smallInt = Integer.valueOf(smallIntStr);
        System.out.println("smallInt: " + smallInt);

        List<Integer> bigNumberList = numList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        String bigIntStr = bigNumberList.stream().map(i -> i.toString()).collect(Collectors.joining());
        int bigInt = Integer.valueOf(bigIntStr);
        System.out.println("bigInt: " + bigInt);

        int diff = bigInt - smallInt;
        System.out.println("diff: " + diff);
        ++steps;
        if (diff == kaprekarConstant) {
            System.out.println("diff == kaprekarConstant: " + (diff == kaprekarConstant));
            return steps;
        } else {
            return this.compute(String.valueOf(diff), steps);
        }
    }
}
