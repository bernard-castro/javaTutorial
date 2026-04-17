package com.others.versioncomparison.version05;

public class VarArgs {

    public static void main(String[] args) {
        int myInt = 10;
        String myString = "string10";
        System.out.printf("This is an integer: %d%n", myInt);
        System.out.printf("This is an integer: %d and a string: %s%n", myInt, myString);

        System.out.println(display("1", "2", "3", "4"));
    }

    private static String display(String... args) {
        String returnStr = "";
        for (String str : args) {
            returnStr += str;
        }
        return returnStr;
    }

}
