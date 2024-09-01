package list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ExampleList {

	public static void main(String args[]) {
		List<Enum1> items1 = Arrays.asList(Enum1.ON, Enum1.OFF, Enum1.OFF); 
		System.out.println("items: " + items1.size());
		List<Enum1> subItems = items1.subList(0, 2);
		System.out.println("subItems: " + subItems.size());
		subItems = new ArrayList<Enum1>(items1.subList(0, 2));
		System.out.println("subItems: " + subItems.size());

        List<Enum1> items2 = Arrays.asList(Enum1.ON, Enum1.OFF, Enum1.OFF); 
        System.out.println("items1: " + items1.toString());

        String[] sArr = new String[]{"A","B","C"};
        System.out.println("sArr: " + sArr);
        System.out.println("sArr: " + Arrays.asList(sArr));

        List<String> sList = new ArrayList<>();
        sList.add("A");
        sList.add("B");
        sList.add("C");
        System.out.println("sList: " + sList);
	}

}

enum Enum1 {
    ON,
    OFF
}
