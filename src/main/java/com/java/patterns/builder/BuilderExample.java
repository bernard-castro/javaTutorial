package com.java.patterns.builder;

public class BuilderExample {
    public static void main(String[] args) {
        Computer comp = new Computer.Builder("500 GB", "16 GB")
                .setGraphicsCardEnabled(true)
                .build();
    }
}
