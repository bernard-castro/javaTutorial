package com.patterns.record;

public class InstanceOfExample {

    public static void main(String[] args) {
        InstanceOfExample instanceOfExample = new InstanceOfExample();

        Point point = new Point(10, 20);
        instanceOfExample.print(point);

        ColoredPoint coloredPoint = new ColoredPoint(point, "blue");
        instanceOfExample.print(coloredPoint);
    }

    public void print(Object obj) {

/*
        // Using var for Inference
        if (obj instanceof Point(var x, var y)) {
            System.out.println("Inferred coordinates: " + x + ", " + y);
        }
*/

        if (obj instanceof Point(int x, int y)) {
            System.out.println("Instance of Point with X: " + x + ", Y: " + y);
        } else if (obj instanceof ColoredPoint(Point(int x, int y), String color)) {
            System.out.println("Instance of ColoredPoint with Point at (" + x + "," + y + "), color " + color);
        }
    }

}
