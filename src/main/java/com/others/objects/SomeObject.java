package com.others.objects;

import java.util.Objects;

public class SomeObject {

    String name;
    byte age;
    String address;
    String city;
    String state;
    short zip;

    public SomeObject(String name, byte age, String address, String city, String state, short zip) {
        super();
        this.name = name;
        this.age = age;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, address, city, state, zip);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || this.getClass() != obj.getClass())
            return false;
        final SomeObject person = (SomeObject) obj;
        return Objects.equals(this.name, person.name)
                && Objects.equals(this.age, person.age)
                && Objects.equals(this.address, person.address)
                && Objects.equals(this.city, person.city)
                && Objects.equals(this.state, person.state)
                && Objects.equals(this.zip, person.zip);
    }

}
