package com.java.patterns.builder;

public class Computer {
    // Required parameters
    private final String HDD;
    private final String RAM;

    // Optional parameters
    private final boolean isGraphicsCardEnabled;
    private final boolean isBluetoothEnabled;

    // Private constructor ensures objects are only created via the Builder
    private Computer(Builder builder) {
        this.HDD = builder.HDD;
        this.RAM = builder.RAM;
        this.isGraphicsCardEnabled = builder.isGraphicsCardEnabled;
        this.isBluetoothEnabled = builder.isBluetoothEnabled;
    }

    // Static nested Builder class
    public static class Builder {
        private final String HDD;
        private final String RAM;
        private boolean isGraphicsCardEnabled;
        private boolean isBluetoothEnabled;

        public Builder(String hdd, String ram) {
            this.HDD = hdd;
            this.RAM = ram;
        }

        public Builder setGraphicsCardEnabled(boolean isEnabled) {
            this.isGraphicsCardEnabled = isEnabled;
            return this; // Returns builder for chaining
        }

        public Builder setBluetoothEnabled(boolean isEnabled) {
            this.isBluetoothEnabled = isEnabled;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}