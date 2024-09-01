package com.java.review.compare;

import java.util.Comparator;

class SortByRoll implements Comparator<StudentComparator> {

    // Used for sorting in ascending order of
    // roll number
    public int compare(StudentComparator a, StudentComparator b) {
        return a.rollno - b.rollno;
    }
}
