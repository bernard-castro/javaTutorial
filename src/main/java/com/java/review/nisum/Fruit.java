package com.java.review.nisum;

class Fruit {
    private String name;
    private int count;

    public Fruit(String name, int count) {
        this.name = name;
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    @Override
    public String toString() {
        return name + "=" + count;
    }
}
