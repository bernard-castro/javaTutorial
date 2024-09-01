package com.workbridge.string;


public class StringIsSubstring {

    /*
     * check if a string is a substring of other string
     */
    public static void main(String[] args) {

        String str = "Hello world";
        String subStr = "Hello";

        System.out.println(str.contains(subStr));
        System.out.println(str.indexOf(subStr) != -1);
        
    }
}
