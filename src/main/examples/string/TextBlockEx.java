package string;

public class TextBlockEx {

    static String str1 = """
            This is an example \
            of a string.
            """;

    static String str2 = """
            This is an example
            of a string.
            """.stripIndent();

    public static void main(String[] args) {
        System.out.println(str1);
        System.out.println(str2);
    }

}
