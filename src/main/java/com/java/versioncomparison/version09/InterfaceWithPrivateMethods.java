package com.java.versioncomparison.version09;

/*
 * Interface Private Method
 * Interfaces in the upcoming JVM version can have private methods, which can be used to split lengthy default methods:
 */
interface InterfaceWithPrivateMethods {
    
    private static String staticPrivate() {
        return "static private";
    }
    
    private String instancePrivate() {
        return "instance private";
    }
    
    default void check() {
        String result = staticPrivate();
        InterfaceWithPrivateMethods pvt = new InterfaceWithPrivateMethods() {
            // anonymous class
        };
        result = pvt.instancePrivate();
    }
}