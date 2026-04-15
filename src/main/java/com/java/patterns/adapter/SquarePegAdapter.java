package com.java.patterns.adapter;

public class SquarePegAdapter extends RoundPeg {
    private final SquarePeg peg;

    public SquarePegAdapter(SquarePeg peg) {
        super(0); // Initialize with dummy value
        this.peg = peg;
    }

    @Override
    public double getRadius() {
        // The adapter calculates the minimum radius needed to fit a square
        return (Math.sqrt(Math.pow((peg.getWidth() / 2), 2) * 2));
    }
}