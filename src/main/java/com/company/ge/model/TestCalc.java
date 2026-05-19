package com.company.ge.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestCalc {

    @Test
    public void down() {
        Rectangle r1 = new Rectangle();
        r1.SW = new Coordinates(1, 1);
        r1.NE = new Coordinates(8, 4);

        Rectangle r2 = new Rectangle();
        r2.SW = new Coordinates(2, 2);
        r2.NE = new Coordinates(6, 8);

        Calculator calc = new Calculator();

        int result = calc.overLappingArea(r1, r2);

        assertEquals(8, result);
    }

    @Test
    public void inside() {
        Rectangle r1 = new Rectangle();
        r1.SW = new Coordinates(2, 2);
        r1.NE = new Coordinates(8, 4);

        Rectangle r2 = new Rectangle();
        r2.SW = new Coordinates(1, 6);
        r2.NE = new Coordinates(10, 10);

        Calculator calc = new Calculator();

        int result = calc.overLappingArea(r1, r2);

        assertEquals(0, result);
    }

    @Test
    public void right() {
        Rectangle r1 = new Rectangle();
        r1.SW = new Coordinates(1, 1);
        r1.NE = new Coordinates(8, 8);

        Rectangle r2 = new Rectangle();
        r2.SW = new Coordinates(2, 2);
        r2.NE = new Coordinates(4, 4);

        Calculator calc = new Calculator();

        int result = calc.overLappingArea(r1, r2);

        assertEquals(4, result);
    }


    @Test
    public void outside() {
        Rectangle r1 = new Rectangle();
        r1.SW = new Coordinates(1, 1);
        r1.NE = new Coordinates(4, 4);

        Rectangle r2 = new Rectangle();
        r2.SW = new Coordinates(1, 5);
        r2.NE = new Coordinates(5, 10);

        Calculator calc = new Calculator();

        int result = calc.overLappingArea(r1, r2);

        assertEquals(0, result);
    }


}
