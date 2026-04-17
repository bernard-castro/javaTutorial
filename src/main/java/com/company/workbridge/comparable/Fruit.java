package com.company.workbridge.comparable;


public class Fruit implements Comparable<Fruit> {

    public String fruitName;
    public String fruitDesc;
    public int quantity;

    public Fruit(String fruitName, String fruitDesc, int quantity) {
        super();
        this.fruitName = fruitName;
        this.fruitDesc = fruitDesc;
        this.quantity = quantity;
    }

    public int compareTo(Fruit compareFruit) {

        //ascending order
        return this.quantity - compareFruit.quantity;

        //descending order
        //return compareFruit.quantity - this.quantity;

    }
}