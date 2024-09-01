package com.chase;

public class Problem2_Recursion {

    public static void main(String[] args) {
        
        String s = "ABCD";
        String rev = new Problem2_Recursion().reverseString(s);
        System.out.println(rev);
    }
    
    public String reverseString(String inputStr) {
        //Requirements: reverse the input string by using recursion.
        if (inputStr.length() == 0) {
            return "";
        }
        
        String revStr = inputStr.substring(inputStr.length()-1) + this.reverseString(inputStr.substring(0, inputStr.length()-1));
        return revStr;
    }
}
