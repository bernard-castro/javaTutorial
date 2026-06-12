package com.others.versioncomparison.version12;

public class PatternMatchingForInstanceof_Preview {
    static void main() {
        Object obj = "Hello World!";
        if (obj instanceof String) {
            String s = (String) obj;
            int length = s.length();
        }

        if (obj instanceof String s) {
            int length = s.length();
        }
    }
}
