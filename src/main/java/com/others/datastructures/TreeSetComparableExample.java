package com.others.datastructures;

import java.util.TreeSet;

public class TreeSetComparableExample {
    public static void main(String[] args) {
        TreeSet<Student> students = new TreeSet<>();

        students.add(new Student("Alice", 101));
        students.add(new Student("Bob", 103));
        students.add(new Student("Charlie", 102));
        // This student has the same ID as the first, so it will be ignored as a duplicate
        students.add(new Student("David", 101));

        for (Student student : students) {
            System.out.println(student);
        }
    }
}