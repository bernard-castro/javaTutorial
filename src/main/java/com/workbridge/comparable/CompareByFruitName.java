package com.workbridge.comparable;

import java.util.Comparator;

public class CompareByFruitName implements Comparator<Fruit> {

        public int compare(Fruit a, Fruit b)
        {
            return a.fruitName.compareTo(b.fruitName);
        }
}
