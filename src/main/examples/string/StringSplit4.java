package string;

public class StringSplit4 {

    public static void main(String[] args) {
        String[] binArr = "234123".split(",");
        for (int i = 0; i < binArr.length; i++) {
            System.out.println(binArr[i]);
        }
        System.out.println("");
        binArr = "1111,234123".split(",");
        for (int i = 0; i < binArr.length; i++) {
            System.out.println(binArr[i]);
        }
    }
}

