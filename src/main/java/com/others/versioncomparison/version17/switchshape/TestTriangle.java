package com.others.versioncomparison.version17.switchshape;

public class TestTriangle {
    static void testTriangle(Shape s) {
        switch (s) {
            case null:
                break;
            case Triangle t:
                if (t.calculateArea() > 100) {
                    System.out.println("Large triangle");
                    break;
                } else {
                    System.out.println("Triangle");
                }
            default:
                System.out.println("Unknown!");
        }
    }

    static void testTriangle2(Shape s) {
        switch (s) {
            case null -> {
            }
            case Triangle t when (t.calculateArea() > 100) -> System.out.println("Large triangle");
            case Triangle t -> System.out.println("Triangle");
            default -> System.out.println("Unknown!");
        }
    }
}
