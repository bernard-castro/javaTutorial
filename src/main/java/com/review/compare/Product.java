package com.review.compare;

class Product {
    private final String category;
    private final int price;
    // ... constructor, getters, setters, toString omitted for brevity ...

    public Product(String category, int price) {
        this.category = category;
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Product{category='" + category + "', price=" + price + '}';
    }
}