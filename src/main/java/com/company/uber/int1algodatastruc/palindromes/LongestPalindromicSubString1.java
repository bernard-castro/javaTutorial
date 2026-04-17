package com.company.uber.int1algodatastruc.palindromes;

/*
5. Longest Palindromic Substring
Medium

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
If we use brute-force and check whether for every start and end position a substring
 is a palindrome we have O(n^2) start - end pairs and O(n) palindromic checks. Can we
  reduce the time for palindromic checks to O(1) by reusing some previous computation.
 */

public class LongestPalindromicSubString1 {

    int begIdx, endIdx;
    int maxLen;
    char[] charArr;

    public static void main(String[] args) {
        LongestPalindromicSubString1 palindrome = new LongestPalindromicSubString1();
        String input = "cacaabaad";
        System.out.println("input: " + input);
        String result = palindrome.longestPalindrome(input);
        System.out.println("begIdx: " + palindrome.begIdx);
        System.out.println("endIdx: " + palindrome.endIdx);
        System.out.println("maxLen: " + palindrome.maxLen);
        System.out.println("longest: " + result);
    }

    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return s;
        charArr = s.toCharArray();
        for (int i = 0; i < s.length(); i++) {
            expand(i, i);
            expand(i, i + 1);
        }
        return s.substring(begIdx, endIdx + 1);
    }

    void expand(int left, int right) {
        while ((left >= 0) && right < charArr.length && charArr[left] == charArr[right]) {
            left--;
            right++;
        }
        int currentLen = right - left - 1;
        if (currentLen > maxLen) {
            maxLen = currentLen;
            begIdx = left + 1;
            endIdx = right - 1;
        }
    }
}
