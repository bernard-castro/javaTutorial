package com.java.review.singleton;

// Using Enum
enum Color {

    RED(1), GREEN(2), YELLOW(3);

    private int nCode;

    private Color(int _nCode) {

        this.nCode = _nCode;

    }

//    @Override
//    public String toString() {
//        return String.valueOf(this.nCode);
//    }

}

enum Status {
    DRAFT,CONFIGURED,APPROVED;
}
public class SingletonEnum {

    public static void main(String[] args) {
        Color red = Color.RED;
        Color red2 = Color.RED;
        System.out.println(red == red2); // return true

        Status status1 = Status.APPROVED;
        Status status2 = Status.APPROVED;
        System.out.println(status1 == status2); // return true
    }
}