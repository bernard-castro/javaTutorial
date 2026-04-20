package com.patterns.record;

public class SwitchExample {

    public static void main(String[] args) {
        SwitchExample switchExample = new SwitchExample();

        Point point = new Point(10, 20);
        System.out.println(switchExample.describe(point));

        ColoredPoint coloredPoint = new ColoredPoint(point, "blue");
        System.out.println(switchExample.describe(coloredPoint));

        System.out.println(switchExample.describe(null));

        System.out.println(switchExample.describe(new Object()));

    }

    public String describe(Object obj) {
        return switch (obj) {
            case Point(int x, int y) -> "A point at " + x + ", " + y;
            case ColoredPoint(Point p, String c) -> "A " + c + " point at " + p.x() + " and " + p.y();
            case null -> "It's null";
            default -> "Unknown object";
        };
    }
}
