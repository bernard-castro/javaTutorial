package com.review.compare;

import java.util.Comparator;

class StudentComparator implements Comparator<StudentComparator> {

    int rollno;
    String name, address;

    // Constructor
    public StudentComparator(int rollno, String name, String address) {
        this.rollno = rollno;
        this.name = name;
        this.address = address;
    }

    // Used to print student details in main()
    public String toString() {
        return this.rollno + " " + this.name + " " + this.address;
    }

    @Override
    public int compare(StudentComparator o1, StudentComparator o2) {
        return o1.name.compareTo(o2.name);
        // TODO Auto-generated method stub
        //return 0;
    }
}
