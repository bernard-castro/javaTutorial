package string;

public class StringBufferExample1 {

    public static void main(String[] args) {
        String str = "General Electric";
        StringBuffer sb = new StringBuffer();
        for (String s : str.split(" ")) {
            sb.append(shift(s, 3));
            sb.append(" ");
        }
        System.out.println(sb.toString());
    }

    public static String shift(final String input, final int shift) {
        if (input == null || input.length() == 0) {
            return "";
        }
        int length = input.length();
        int offSet = shift % length;
        return input.substring(offSet, length) + input.substring(0, offSet);
    }
}
