package com.java.review.hired.ancestry;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Palindromes {

    public static void main(String[] args) {
        String input = "aabaa";
        System.out.println(input);
        int result = printAllPalindromes("aabaa");
        System.out.println(result);
    }

    private static int printAllPalindromes(String c) {
        if (c == null || c.length() == 0) {
            return 0;
        }
        Set<String> setStr = new HashSet<String>();

        for (int i = 0; i < c.length()-1; i++) {
            for (int k = i + 2; k <= c.length(); k++) {
                String subStr = c.substring(i, k);
                System.out.println("subStr: " + subStr);
                setStr.add(subStr);
            }
        }
        System.out.println("");

        int count = 0;
        for (Iterator<String> iter = setStr.iterator() ; iter.hasNext();) {
            String str = iter.next();
            String strRev = new StringBuilder(str).reverse().toString();
            if (str.equals(strRev)) {
                System.out.println("str: " + str);
                ++count;
            }
        }
        return count;
    }

}
