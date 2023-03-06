package com.ge;

public class CountWords02 {

    private static final String text = "Now \tis the time\n" 
                                    + "for all good men\n" 
                                    + "to come to the aid\n" 
                                    + "of their country\n" 
                                    + "and pay their due taxes";

    private static final int len = text.length();

    public static void main(String args[]) {
        boolean isWordFound = false;
        int numChars = 0;
        int numWords = 0;
        int numLines = 0;

        for (int i = 0; i < len; i++) {
            final char c = text.charAt(i);
            numChars++;
            if (c != '\n' && c != '\t' && c != ' ') {
                isWordFound = true;
            } else {
                if (c == '\n') {
                    numLines++;
                    if (isWordFound) {
                        numWords++;
                        isWordFound = false;
                    }
                }
                if (c == '\t') {
                    if (isWordFound) {
                        numWords++;
                        isWordFound = false;
                    }
                }
                if (c == ' ') {
                    if (isWordFound) {
                        numWords++;
                        isWordFound = false;
                    }
                }
            }
        }
        if (isWordFound) {
            numWords++;
        }

        System.out.println("\t" + numLines + "\t" + numWords + "\t" + numChars);
    }

}