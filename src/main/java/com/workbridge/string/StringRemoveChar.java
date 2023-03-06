package com.workbridge.string;


public class StringRemoveChar {

    /*
     * remove a character from a String
     */
    public static void main(String[] args) {

        String str = "Hello";

        System.out.println(new StringBuilder(str).deleteCharAt(str.indexOf('e')));
        System.out.println(new StringBuilder(str).deleteCharAt(1));
        
    }
}
