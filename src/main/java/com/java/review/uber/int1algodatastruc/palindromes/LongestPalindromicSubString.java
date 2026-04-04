package com.java.review.uber.int1algodatastruc.palindromes;

/*
Example 1:

Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.
Example 2:

Input: s = "cbbd"
Output: "bb"

Constraints:

1 <= s.length <= 1000
s consist of only digits and English letters.

Hint 1
How can we reuse a previously computed palindrome to compute a larger palindrome?

Hint 2
If “aba” is a palindrome, is “xabax” a palindrome? Similarly, is “xabay” a palindrome?

Hint 3
Complexity based hint:
If we use brute-force and check whether for every start and end position a substring is a palindrome we have O(n^2) start - end pairs and O(n) palindromic checks. Can we reduce the time for palindromic checks to O(1) by reusing some previous computation.

 */
public class LongestPalindromicSubString {

    private int low, maxLen, high;
    private char[] arr;
    private static String input;

    public static void main(String[] args) {
        LongestPalindromicSubString palindrome = new LongestPalindromicSubString();
        input = "cacaabaad";
        System.out.println("input: " + input);
        String result = palindrome.longestPalindrome(input);
        System.out.println("low: " + palindrome.low);
        System.out.println("high: " + palindrome.high);
        System.out.println("maxLen: " + palindrome.maxLen);
        System.out.println("longest: " + result);
        System.out.println("subString: " + input.substring(palindrome.low, palindrome.high));
    }

    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return s;
        arr = s.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            expand(i, i);     // Odd length palindromes (e.g., "aba")
            expand(i, i + 1); // Even length palindromes (e.g., "abba")
        }
        return s.substring(low, low + maxLen);
    }

    private void expand(int left, int right) {
        while ((left >= 0) && right < arr.length && arr[left] == arr[right]) {
            left--;
            right++;
        }
        // After the loop, left and right are one step beyond the valid palindrome boundaries
        int currentLen = right - left - 1;
        if (currentLen > maxLen) {
            maxLen = currentLen;
            low = left + 1; // Correct start index
            high = right;
            System.out.println(input.substring(low, maxLen));
        }
    }

}
