package com.java.patterns.adapter;

// Target: What the client expects
public class RoundPeg {
    private final double radius;

    public RoundPeg(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }
}