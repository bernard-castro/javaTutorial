package list;

import java.util.ArrayList;
import java.util.List;

public class SubListExample {

    static int insertUpdateTransactionRecordsSize = 2;

    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        list.add("01");
        list.add("02");
        list.add("03");
        list.add("04");
        list.add("05");
        list.add("06");
        list.add("07");
        list.add("08");
        list.add("09");
        list.add("10");
        list.add("11");
        list.add("12");
        list.add("13");

        int fromIndex = 0;
        int toIndex = insertUpdateTransactionRecordsSize;

        int printCountTotal = 0;
        while (fromIndex < list.size()) {
            if (toIndex > list.size()) {
                toIndex = list.size();
            }
            List<String> subList = list.subList(fromIndex, toIndex);
            int printCount = printSubList(subList);
            printCountTotal += printCount;
            fromIndex = toIndex;
            toIndex += insertUpdateTransactionRecordsSize;
        }

        System.out.println("printCountTotal: " + printCountTotal);
    }

    private static int printSubList(List<String> subList) {
        int count = 0;
        for (String str : subList) {
            System.out.println("str: " + str);
            count++;
        }
        return count;
    }
}
