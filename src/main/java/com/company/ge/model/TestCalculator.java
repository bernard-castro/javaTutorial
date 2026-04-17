package com.company.ge.model;

public class TestCalculator {

    /**
     * @param args
     */
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();
        r1.SW = new Coordinates(1, 1);
        r1.NE = new Coordinates(8, 4);

        Rectangle r2 = new Rectangle();
        r2.SW = new Coordinates(2, 2);
        r2.NE = new Coordinates(6, 8);

        Calculator calc = new Calculator();

        int result = calc.overLappingArea(r1, r2);

        System.out.println(result);

    }

}
