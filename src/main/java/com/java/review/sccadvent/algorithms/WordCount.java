package com.java.review.sccadvent.algorithms;

import org.assertj.core.util.Strings;

import java.util.Arrays;

public class WordCount {

    public static void main(String args[]) {
        String input = "Test with tab\tand new line\n"
                + "plus excalamation !and pound # \n"
                + "plus percent %and dash - \n"
                + "plus comma, colon: and a semi colon\n"
                + "plus apostrophe's\n"
                + "and 999 las99tly number9.99";
        System.out.println("Number of words is: " + wordCounter(input));
    }

    static long wordCounter(String input) {
        System.out.println("input: " + input);
        if (Strings.isNullOrEmpty(input)) {
            return 0;
        }
        /*
          ^' - allow words with apostrophe
          and
          \p{Nd} - decimal digit numbers are not words
          \p{P} - punctuation marks are not words
          \s - whitespace are not words
         */
        String[] result = input.split("[[^']&&\\p{Nd}\\p{P}\\s]+");
        return result.length;
    }
}