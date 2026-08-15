package com.others.versioncomparison.version14;

public class InstanceOfPatternMatching {
    Object obj;

    InstanceOfPatternMatching(Object obj) {
        this.obj = obj;
    }

    static void main(String[] args) {
        InstanceOfPatternMatching instance = new InstanceOfPatternMatching("Hello");

        if (instance.obj instanceof String) {
            String str = (String) instance.obj;
            int len = str.length();
            System.out.println("String: \"" + str + "\" Length: " + len);
        }
        if (instance.obj instanceof String str) {
            int len = str.length();
            System.out.println("String: \"" + str + "\" Length: " + len);
        }
    }
}
