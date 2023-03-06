package string;

public class StringEx {

    public static void main(String[] args) {
        String input = "A,A,A,A,A,A,";
        System.out.println(input);
        input = input.substring(0, input.lastIndexOf(","));
        System.out.println(input);
    }

}
