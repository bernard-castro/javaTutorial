package casting;

import java.util.ArrayList;
import java.util.List;

public class ListOfArray {

    /**
     * @param args
     */
    public static void main(String[] args) {
        Integer[] intArr = new Integer[]{
            new Integer(510)
        };
        List<Object[]> objects = new ArrayList<Object[]>();
        objects.add(intArr);
        Object[] objArr = objects.get(0);
        System.out.println("Done.");
    }

}
