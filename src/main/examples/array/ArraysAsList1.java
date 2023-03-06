package array;

import java.util.Arrays;
import java.util.List;

public class ArraysAsList1 {

    private static final List<String> cardStatuses1 = Arrays.asList("ACTIVATED", "PULLED", "ORDERED",
            "SHIPPED");
    private static final List<String> cardStatuses2 = Arrays.asList(new String[]{
            "ACTIVATED", "PULLED", "ORDERED", "SHIPPED"
    });

    public static void main(String[] args) {
        for (String cardStatus : cardStatuses1) {
            System.out.println("1cardStatus: \"" + cardStatus + "\"");
        }
        for (String cardStatus : cardStatuses2) {
            System.out.println("2cardStatus: \"" + cardStatus + "\"");
        }
    }
}
