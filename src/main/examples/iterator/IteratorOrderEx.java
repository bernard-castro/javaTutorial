package iterator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class IteratorOrderEx {
    public static void main(String[] args) {
        List<Integer> integerList = new ArrayList<>();
        Arrays.asList(new Integer(0));
        new ArrayList<Integer>(new Integer(1));
        for(int i=0; i<10000; i++) {
            integerList.add(i);
        }
        Iterator<Integer> iter = integerList.iterator();
        for(int i=0; i<1000 && iter.hasNext(); i++) {
            Integer iterInt = iter.next();
            if (i != iterInt)
            System.out.println(i + " and " + iterInt + " are not equal.");
        }
    }
}
