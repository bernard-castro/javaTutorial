package com.company.chase;

import java.util.Objects;

public class Person {

    String name;
    byte age;
    String address;
    String city;
    String state;
    short zip;

    public Person(String name, byte age, String address, String city, String state, short zip) {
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
//        int result = 17;
//        result = 31 * result + name.hashCode();
//        result = 31 * result + age;
//        result = 31 * result + address.hashCode();
//        result = 31 * result + city.hashCode();
//        result = 31 * result + state.hashCode();
//        result = 31 * result + zip;
//
//        return result;
        return Objects.hash(name, age, address, city, state, zip);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || this.getClass() != obj.getClass())
            return false;
        final Person person = (Person) obj;
        return Objects.equals(this.name, person.name)
                && Objects.equals(this.age, person.age)
                && Objects.equals(this.address, person.address)
                && Objects.equals(this.city, person.city)
                && Objects.equals(this.state, person.state)
                && Objects.equals(this.zip, person.zip);
//        if (!(obj instanceof Person)) {
//            return false;
//        }
//        if (obj == this) {
//            return true;
//        }
//        Person p = (Person) obj;
//
//        return this.name.equals(p.name) && this.age == p.age && this.address.equals(p.address)
//                && this.city.equals(p.city) && this.state.equals(p.state) && this.zip == p.zip;
    }

}
