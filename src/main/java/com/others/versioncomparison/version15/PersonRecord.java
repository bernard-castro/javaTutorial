package com.others.versioncomparison.version15;

public record PersonRecord(String name, int age, String email) {

    // can override constructor
    public PersonRecord {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }
}
