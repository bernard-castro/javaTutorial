package com.java.review.nisum;

class FruitComparable implements Comparable<FruitComparable> {
    private String name;
    private int count;

    public FruitComparable(String name, int count) {
        this.name = name;
        this.count = count;
    }

    @Override
    public int compareTo(FruitComparable fruit) {
        return Integer.compare(fruit.count, count);
    }

    public int getCount() {
        return count;
    }

    @Override
    public String toString() {
        return name + "=" + count;
    }
}
