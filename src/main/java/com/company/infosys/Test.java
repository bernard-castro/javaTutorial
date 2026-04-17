package com.company.infosys;

import java.util.HashMap;
import java.util.Map;

public class Test {

    public static void main(String[] args) {
        // pwwkew
        // wke
        // kew

        String input = "pwwkew";
        System.out.println(Test.longestNonRepeating(input));
    }

    public static String longestNonRepeating(String input) {
        String result = "";

        if (input == null || input.length() == 0)
            return result;
        if (input.length() == 1)
            return input;

        Map<String, Integer> map = new HashMap<String, Integer>();

        for (int i = 0; i < input.length(); i++) {
            String key = Character.toString(input.charAt(i));
            if (map.containsKey(key)) {
                Integer value = map.get(key);
                map.put(key, ++value);
            } else {
                map.put(key, 1);
            }
        }

        StringBuilder sb = new StringBuilder();
        String prev = "";
        for (int i = 0; i < input.length(); i++) {
            String key = Character.toString(input.charAt(i));
            if (map.get(key) == 1) {
                Integer prevCnt = map.get(prev);
                if (prevCnt != null && prevCnt > 1) {
                    sb.append(prev).append(key);
                } else {
                    sb.append(key);
                }
            } else {
                if (result.length() < sb.length()) {
                    result = sb.toString();
                }
                sb = new StringBuilder();
            }
            prev = key;
        }
        // pwwkew
        return result;
    }
}
