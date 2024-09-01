package hashset;

import java.util.HashSet;

public class HashSetDemo {

    public static void main(String args[]) {

        // create hash set
        HashSet<String> newset = new HashSet<String>();

        // populate hash set
        newset.add("Learning");
        newset.add("Easy");
        newset.add("Simply");

        System.out.println("Values before remove: " + newset);
        System.out.println("newset.contains(\"Easy\"): " + newset.contains("Easy"));

        // remove "Easy" from set
        boolean isremoved = newset.remove("Easy");
        System.out.println("isremoved: " + isremoved);
        System.out.println("newset.contains(\"Easy\"): " + newset.contains("Easy"));

        System.out.println("Values after remove: " + newset);
    }
}
