package com.others.versioncomparison.version17;

public class JEP406NullTraditional {

    public static void main(String[] args) {

        testString("Java 16");  // Ok
        testString("Java 11");  // LTS
        testString("");         // Ok
        testString(null);       // Unknown!
    }

    static void testString(String s) {
        if (s == null) {
            System.out.println("Unknown!");
            return;
        }
        switch (s) {
            case "Java 11", "Java 17" -> System.out.println("LTS");
            default -> System.out.println("Ok");
        }
    }

}