package com.others.versioncomparison.version17.patternmatchingswitch;

public class PatternMatchingForSwitch {
    static void main() {
        Human human = new Human("John", 25, "Engineer");
        System.out.println(new PatternMatchingForSwitch().checkObject(human));
    }

    public String checkObject(Object obj) {
        return switch (obj) {
            case Human h -> "Name: %s, age: %s and profession: %s".formatted(h.name(), h.age(), h.profession());
            case Circle c -> "This is a circle";
            case Shape s -> "It is just a shape";
            case null -> "It is null";
            default -> "It is an object";
        };
    }

    public String checkShape(Shape shape) {
        return switch (shape) {
            case Triangle t when (t.getNumberOfSides() != 3) -> "This is a weird triangle";
            case Circle c when (c.getNumberOfSides() != 0) -> "This is a weird circle";
            default -> "Just a normal shape";
        };
    }

    record Human(String name, int age, String profession) {
    }
}
