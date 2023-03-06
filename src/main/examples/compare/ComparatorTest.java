package compare;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class ComparatorTest {

    public static void main (String[] args)
    {
        List<StudentComparator> ar = new ArrayList<StudentComparator>();
        ar.add(new StudentComparator(111, "bbbb", "london"));
        ar.add(new StudentComparator(131, "aaaa", "nyc"));
        ar.add(new StudentComparator(121, "cccc", "jaipur"));
 
        System.out.println("Unsorted");
        for (int i=0; i<ar.size(); i++)
            System.out.println(ar.get(i));
 
        Collections.sort(ar, new SortByRoll());
 
        System.out.println("\nSorted by rollno");
        for (int i=0; i<ar.size(); i++)
            System.out.println(ar.get(i));
 
        Collections.sort(ar, new SortByName());
 
        System.out.println("\nSorted by name");
        for (int i=0; i<ar.size(); i++)
            System.out.println(ar.get(i));
    }
}
