package number;


public class MathExample {

    public static void main(String[] args) {
        // Math.random() returns a number from 0.0 to less than one.

        // If I want to return an integer from zero to 3, I would do:
        double d1 = Math.random() * 4;
        int i1 = (int) Math.floor(d1);
        System.out.println("i1: " + i1 + " - " + "d1: " + d1);

        // From one to 3, I would do:
        double d2 = Math.random() * 3;
        int i2 = (int) Math.ceil(d2);
        System.out.println("i2: " + i2 + " - " + "d2: " + d2);

        // But what if I wanted to do it from tree to five? Is it this:
        int i3 = (int) Math.random() * 5 + 3;
        System.out.println(i3);
    }
}
