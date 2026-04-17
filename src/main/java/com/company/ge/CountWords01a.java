package com.company.ge;

public class CountWords01a {

    private static final String text = "Now \tis the time\n"
            + "for all good men\n"
            + "to come to the aid\n"
            + "of their country\n"
            + "and pay their due taxes\n";

    private static final int len = text.length();

    public static void main(String args[]) {

        boolean isWordFound = false;
        int numLines = 0;
        int numWords = 0;
        int numChars = 0;
        for (int i = 0; i < len; i++) {
            char c = text.charAt(i);
            numChars++;
            switch (c) {
                case '\n':
                    numLines++;
                case '\t':
                case ' ':
                    if (isWordFound) {
                        numWords++;
                        isWordFound = false;
                    }
                    break;
                default:
                    isWordFound = true;
            }
        }
        if (isWordFound) {
            numWords++;
        }
        System.out.println("\t" + numLines + "\t" + numWords + "\t" + numChars);
    }

}