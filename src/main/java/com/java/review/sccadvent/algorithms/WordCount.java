package com.java.review.sccadvent.algorithms;

import java.util.Objects;

public class WordCount {

    public static void main(String[] args) {

        String inputString = "Test with tab\tand new line\n"
                + "plus exclamation !and pound # \n"
                + "plus percent %and dash - \n"
                + "plus comma, colon: and a semi colon\n"
                + "plus apostrophe's\n"
                + "and 999 las99tly number9.99";

        System.out.println("inputString: " + inputString);
        System.out.println("\nNumber of words is: " + wordCounter(inputString));
    }

    static long wordCounter(String input) {
        if (Objects.isNull(input) || input.isBlank()) {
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