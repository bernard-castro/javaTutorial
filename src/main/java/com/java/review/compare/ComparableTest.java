package com.java.review.compare;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableTest {

    public static void main(String args[]) {
        List<StudentComparable> al = new ArrayList<StudentComparable>();
        al.add(new StudentComparable(101, "Vijay", 23));
        al.add(new StudentComparable(106, "Ajay", 27));
        al.add(new StudentComparable(105, "Jai", 21));

        Collections.sort(al);
        for (StudentComparable st : al) {
            System.out.println(st.rollno + " " + st.name + " " + st.age);
        }
    }
}