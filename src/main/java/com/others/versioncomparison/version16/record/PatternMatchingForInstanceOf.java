package com.others.versioncomparison.version16.record;

public class PatternMatchingForInstanceOf {

    static void main() {
        Object obj = "TEST";

        // traditional way
        if (obj instanceof String) {
            String t = (String) obj;
            // do some logic...
        }

        // pattern matching
        if (obj instanceof String t) {
            // do some logic
        }
    }
}
