package com.workbridge.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CompareTest {

    public static void main(String[] args) {
        List<Fruit> list = new ArrayList<>();
        list.add(new Fruit("Orange", "Asian", 20));
        list.add(new Fruit("Apple", "Red apples", 10));
        list.add(new Fruit("Acai", "Amazon", 30));

        System.out.println("Unsorted");
        for (Fruit fruit : list) {
            System.out.println(fruit.fruitName + "\t" + fruit.quantity);
        }

        Collections.sort(list);

        System.out.println("\nSort by quantity");
        for (Fruit fruit : list) {
            System.out.println(fruit.fruitName + "\t" + fruit.quantity);
        }

        Collections.sort(list, new CompareByFruitName());

        System.out.println("\nSort by name");
        for (Fruit fruit : list) {
            System.out.println(fruit.fruitName + "\t" + fruit.quantity);
        }
        
    }
}
