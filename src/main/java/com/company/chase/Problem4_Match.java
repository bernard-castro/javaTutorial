package com.company.chase;

import java.util.HashSet;
import java.util.Set;

public class Problem4_Match {

    public static void main(String[] args) {

        boolean isMatch = new Problem4_Match().doTheyMatch(
                new Person("Norman", (byte) 15, "Add1", "Sunnyvale", "CA", (short) 94566),
                new Person("Norman", (byte) 15, "Add1", "Sunnyvale", "CA", (short) 94566));
        System.out.println("isMatch: " + isMatch);
    }

    public boolean doTheyMatch(Person p1, Person p2) {
        // Are they equal?
        boolean isEqual1 = p1.equals(p2);
        System.out.println("isEqual1: " + isEqual1);

        // If I add both to a Set does it enforce uniqueness?
        Set<Person> setPerson = new HashSet<Person>();
        setPerson.add(p1);
        boolean isEqual2 = setPerson.add(p2);
        System.out.println("isEqual2: " + isEqual2);

        // If both conditions above are true, then return true, else false;
        return isEqual1 && !isEqual2;
    }

}
