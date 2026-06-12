package com.others.versioncomparison.version12;

public class Employee {
    String name;
    int age;
    String city;

    Employee(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    Employee() {
    }

    void print() {
        System.out.println(name + " " + age + " " + city);
    }

    int getAge() {
        return age;
    }

    void setAge(int age) {
        this.age = age;
    }

    String getCity() {
        return city;
    }

    void setCity(String city) {
        this.city = city;
    }

    String getName() {
        return name;
    }

    void setName(String name) {
        this.name = name;
    }

    void set(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    void set(Employee e) {
        this.name = e.name;
        this.age = e.age;
        this.city = e.city;
    }

    void set(Employee e, int age) {
        this.name = e.name;
        this.age = age;
    }

    void set(Employee e, String city) {
        this.name = e.name;
        this.city = city;
    }

    void set(Employee e, int age, String city) {
        this.name = e.name;
        this.age = age;
    }

    void set(int age, String city) {
        this.age = age;
        this.city = city;
    }

    void set(String name) {
        this.name = name;
    }

}