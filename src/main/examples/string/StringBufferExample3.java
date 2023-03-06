package string;

public class StringBufferExample3 {

    public static void main(String[] args) {
        StringBuffer str = new StringBuffer("03456789");
        System.out.println(str);
        str.insert(1, "12");
        System.out.println(str);
    }

}
