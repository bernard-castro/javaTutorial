package com.java.review;

import java.util.Arrays;
import java.util.List;

public class LookAndSay {
    public static void main(String[] args) {
        String input1 = "222331";
        System.out.println(lookAndSay1(input1));
        System.out.println(lookAndSay2(input1));

        int loopCount = 5;
        String input2 = "1";
        System.out.println(input2);
        for (int i = 0; i < loopCount; i++) {
            String output = lookAndSay2(input2);
            System.out.println(output);
            input2 = output;

        }
    }

    private static String lookAndSay2(String inputStr) {
        StringBuilder result = new StringBuilder();

        int occurCtr = 1;

        List<String> arr = Arrays.asList(inputStr.split(""));
        if (arr.size() == 1) {
            result.append(occurCtr).append(arr.get(0));
        } else {
            String tmpNum = String.valueOf(inputStr.charAt(0));
            for (int i = 1; i < arr.size(); i++) {
                String currNum = arr.get(i);
                if (currNum.equals(tmpNum)) {
                    occurCtr++;
                } else {
                    result.append(occurCtr).append(tmpNum);
                    occurCtr = 1;
                    tmpNum = currNum;
                }
            }
            result.append(occurCtr).append(tmpNum);
        }

        return result.toString();
    }

    public static String lookAndSay1(String number) {
        StringBuilder result = new StringBuilder();

        char repeat = number.charAt(0);
        number = number.substring(1);
        int times = 1;

        for (char actual : number.toCharArray()) {
            if (actual != repeat) {
                result.append(times + "" + repeat);
                times = 1;
                repeat = actual;
            } else {
                times += 1;
            }
        }
        return result.toString();
    }
}
