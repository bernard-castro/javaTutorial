package com.java.versioncomparison.version05;

public class VarArgs {

    public static void main(String[] args) {
        int myInt = 10;
        String myString = "string10";
        System.out.println(String.format("This is an integer: %d", myInt));
        System.out.println(String.format("This is an integer: %d and a string: %s", myInt, myString));

        System.out.println(display("1","2","3","4"));
    }

    private static String display(String... args) {
        String returnStr = "";
        for (String str : args) {
            returnStr += str;
        }
        return returnStr;
    }

}
