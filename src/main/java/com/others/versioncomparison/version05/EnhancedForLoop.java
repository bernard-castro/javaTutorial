package com.others.versioncomparison.version05;


public class EnhancedForLoop {

    public static void main(String[] args) {
        String[] array = new String[]{"1", "2"};
        // array = null; // null pointer
        for (String element : array) {
            System.out.println(element);
        }
    }
}
