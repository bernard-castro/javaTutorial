package com.others.versioncomparison.version15;

import java.util.Date;

public class Employee {
    String name;
    int age;
    String city;
    Date hireDate;

    Employee(String name, int age, String city, Date hireDate) {
        this.name = name;
        this.age = age;
        this.city = city;
        this.hireDate = hireDate;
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

    Date getHireDate() {
        return hireDate;
    }

    void setHireDate(Date hireDate) {
        this.hireDate = hireDate;
    }

    public int getYearsOfService() {
        return 0;
    }
}