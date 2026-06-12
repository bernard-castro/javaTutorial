package com.others.versioncomparison.version14;

public class TestBlocksEscxape {
    static void main() {
        /*
            \: to indicate the end of the line, so that a new line character is not introduced
            \s: to indicate a single space
         */
        String multiline = "A quick  \"brown\"  fox jumps over a lazy dog; the lazy dog howls loudly.";
        System.out.println(multiline);
        multiline = """
                A quick \s\"brown\"\s fox jumps over a lazy dog; \
                the lazy dog howls loudly.""";
        System.out.println(multiline);
    }
}
