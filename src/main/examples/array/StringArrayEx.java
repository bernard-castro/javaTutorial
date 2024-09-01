package array;

import java.util.Arrays;

public class StringArrayEx {

    private static void printArray(String[] anArray) {
        String str = "null";
        if (anArray != null) {
            str = Arrays.toString(anArray);
        }
        System.out.println(str);
    }

    public static void main(String[] args) {
        String[] testArray = {
                "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"
        };
        printArray(testArray);
        testArray = new String[]{""};
        printArray(testArray);
        testArray = null;
        printArray(testArray);
    }
}
