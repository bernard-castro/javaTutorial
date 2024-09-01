package com.java.review.compare;

import java.util.Comparator;

class SortByName implements Comparator<StudentComparator> {

    // Used for sorting in ascending order of
    // roll number
    public int compare(StudentComparator a, StudentComparator b)
    {
        return a.name.compareTo(b.name);
    }
}
