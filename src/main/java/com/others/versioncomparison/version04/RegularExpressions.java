package com.others.versioncomparison.version04;

public class RegularExpressions {

    // http://www.vogella.com/tutorials/JavaRegularExpressions/article.html

    public static void main(String[] args) {
        System.out.println("\nCommon Matching Symbols\n");
        System.out.println("Regular Expression\tDescription\n");
        System.out.println(".\t\t\tMatches any character");
        System.out.println("^\t\t\tFinds regex that must match at the beginning of the line.");
        System.out.println("$\t\t\tFinds regex that must match at the end of the line.");
        System.out.println("[abc]\t\t\tSet definition, can match the letter a or b or c.");
        System.out.println(
                "[abc][vz]\t\tSet definition, can match a or b or c followed by either v or z.");
        System.out.println(
                "[^abc]\t\t\tWhen a caret appears as the first character inside square brackets, it negates the pattern. This pattern matches any character except a or b or c.");
        System.out.println(
                "[a-d1-7]\t\t\tRanges: matches a letter between a and d and figures from 1 to 7, but not d1.");
        System.out.println("X|Z\t\t\tFinds X or Z.");
        System.out.println("XZ\t\t\tFinds X directly followed by Z.");
        System.out.println("$\t\t\tChecks if a line end follows.");

        System.out.println("\n\nMeta Characters\n");
        System.out.println("\nRegular Expression\tDescription\n");
        System.out.println("\\d\t\t\tAny digit, short for [0-9]");
        System.out.println("\\D\t\t\tA non-digit, short for [^0-9]");
        System.out.println("\\s\t\t\tA whitespace character, short for [ \\t\\n\\x0b\\r\\f]");
        System.out.println("\\S\t\t\tA non-whitespace character, short for");
        System.out.println("\\w\t\t\tA word character, short for [a-zA-Z_0-9]");
        System.out.println("\\W\t\t\tA non-word character [^\\w]");
        System.out.println("\\S+\t\t\tSeveral non-whitespace characters");
        System.out
                .println("\\b\t\t\tMatches a word boundary where a word character is [a-zA-Z0-9_]");

        System.out.println("\n\nQuantifier\n");
        System.out.println("\nRegular Expression\tDescription\t\t\t\t\t\t\t\t\tExamples\n");
        System.out.println(
                "*\t\t\tOccurs zero or more times, is short for {0,}\t\t\t\t\tX* finds no or several letter X, <sbr /> .* finds any character sequence");
        System.out.println(
                "+\t\t\tOccurs one or more times, is short for {1,}\t\t\t\t\tX+- Finds one or several letter X");
        System.out.println(
                "?\t\t\tOccurs no or one times, ? is short for {0,1}.\t\t\t\t\tX? finds no or exactly one letter X");
        System.out.println(
                "{X}\t\t\tOccurs X number of times, {} describes the order of the preceding liberal\t\\d{3} searches for three digits, .{10} for any character sequence of length 10.");
        System.out.println(
                "{X,Y}\t\t\tOccurs between X and Y times,\t\t\t\t\t\t\t\\d{1,4} means \\d must occur at least once and at a maximum of four.");
        System.out.println(
                "*?\t\t\t? after a quantifier makes it a reluctant quantifier. It tries to find the smallest match. This makes the regular expression stop at the first match.");
    }

}
