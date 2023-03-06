package list;

import java.util.ArrayList;
import java.util.List;

public class ListExample {

    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        list.add("00");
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

        System.out.println(list.contains("12"));
        System.out.println(list.contains("10"));
        
        int fromIndex = 10;
        int limit = 2;
        int toIndex = fromIndex + limit;

        if (list.size() < toIndex) {
            toIndex = list.size();
        }
        System.out.println(list.subList(fromIndex, toIndex));

        List<String> closedLoopAccountTypes = new ArrayList<String>();
        System.out.println(closedLoopAccountTypes.contains(null));

        System.out.println("list.toString(): " + list.toString());
        System.out.println("list.toArray(): " + list.toArray());
        System.out.println("list.toArray().toString(): " + list.toArray().toString());
    }
}
