package shift;

public class ShiftExample {

    /**
     * @param args
     */
    public static void main(String[] args) {
        byteMethod();
        intMethod();
    }

    private static void byteMethod() {
        System.out.println("byte");
        byte a1 = 2 >> 2;
        System.out.println("a1: " + a1);
        byte b1 = (byte) (0 | a1);
        System.out.println("b1: " + b1);
        byte a2 = (byte) (2 << 6);
        System.out.println("a2: " + a2);
        byte b2 = (byte) (0 | a2);
        System.out.println("b2: " + b2);
        System.out.println("");
    }

    private static void intMethod() {
        System.out.println("int");
        int a1 = 2 >> 2;
        System.out.println("a1: " + a1);
        int b1 = 0 | a1;
        System.out.println("b1: " + b1);
        int a2 = 2 << 6;
        System.out.println("a2: " + a2);
        int b2 = 0 | a2;
        System.out.println("b2: " + b2);
        System.out.println("");
    }

}
