package com.patterns.record;

public class RecordPattern {
    //JEP 440: RecordPatterns | Java 21
    //https://openjdk.org/jeps/4040
    //https://www.youtube.com/watch?v=jmVsDDGOlvM

    record Point1(int x, int y) {
    }

    record Line(Point1 point1, Point1 point2) {
    }

    public static void main(String[] args) {

        Object obj1 = new Point1(1, 2);


        //Java 16+
        if (obj1 instanceof Point1(int x1, int y1)) {
            System.out.println(x1);
            System.out.println(y1);
        }

        //Java 21
        //Record patterns allow you to destructure values
        if (obj1 instanceof Point1(int x, int y)) {
            System.out.println(x);
            System.out.println(y);
        }

        //Nested Record Pattern
        Object obj2 = new Line(new Point1(1, 2), new Point1(3, 4));
        //if (obj2 instanceof Line(Point1 p1, Point1(var x, var y))) {
        if (obj2 instanceof Line(var p1, Point1(var x, var y))) {
            System.out.println(p1.x());
            System.out.println(p1.y());
            System.out.println(x);
            System.out.println(y);
        }

        switch (obj2) {
            case Point1(int x1, int y1):
                System.out.println(x1);
                System.out.println(y1);
                break;
            case Line(Point1 p11, Point1(var x, var y)):
                System.out.println(p11.x());
                System.out.println(p11.y());
                System.out.println(x);
                System.out.println(y);
                // ...
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + obj2);
        }
    }
}
