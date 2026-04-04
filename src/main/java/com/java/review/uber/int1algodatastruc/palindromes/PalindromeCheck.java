package com.java.review.uber.int1algodatastruc.palindromes;

import java.util.Stack;

public class PalindromeCheck {

    public static void main(String[] args) {
        String input = "aabaa";
        System.out.println(input);
        boolean result = isPalindrome(input);
        System.out.println(result);

        input = "aabbaa";
        System.out.println(input);
        result = isPalindrome(input);
        System.out.println(result);

        input = "adbaa";
        System.out.println(input);
        result = isPalindrome(input);
        System.out.println(result);
    }

    private static boolean isPalindrome(String s) {
        if (s == null || s.length() == 0) {
            return false;
        }
        Stack<Character> primaryStack = new Stack<>();
        Stack<Character> secondaryStack = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            primaryStack.push(s.charAt(i));
        }
        int midIdx = s.length() / 2;
        for (int i = 0; i < midIdx; i++) {
            secondaryStack.push(primaryStack.pop());
        }
        if (s.length() % 2 != 0) {
            primaryStack.pop();
        }
        for (int i = 0; i < midIdx; i++) {
            char primaryChar = primaryStack.pop();
            char secondaryChar = secondaryStack.pop();
            if (primaryChar != secondaryChar) {
                return false;
            }
        }

        return true;
    }

}
