package com.java.review.compare;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MultiAttributeSortExample {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Electronics", 500));
        products.add(new Product("Clothing", 50));
        products.add(new Product("Electronics", 300));
        products.add(new Product("Clothing", 100));

        // Create a chained comparator using method references
        Comparator<Product> multiAttributeComparator = Comparator
                .comparing(Product::getCategory) // First sort criterion
                .thenComparingInt(Product::getPrice); // Second sort criterion (using thenComparingInt for primitives)

        // Sort the list using the List.sort() method
        products.sort(multiAttributeComparator);

        // Alternatively, use Java Streams for an immutable approach
        List<Product> sortedProductsStream = products.stream()
                .sorted(multiAttributeComparator)
                .collect(Collectors.toList());


        System.out.println("Sorted Products:");
        for (Product product : products) {
            System.out.println(product);
        }
    }
}
