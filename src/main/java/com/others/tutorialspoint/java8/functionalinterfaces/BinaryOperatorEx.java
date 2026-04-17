package com.others.tutorialspoint.java8.functionalinterfaces;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

// BinaryOperator<T> extends BiFunction<T,T,T>
public class BinaryOperatorEx {

    public static void main(String[] args) {

        // BiFunction
        BiFunction<Integer, Integer, Integer> func = (x1, x2) -> x1 + x2;

        Integer result = func.apply(2, 3);

        System.out.println(result); // 5

        // BinaryOperator
        BinaryOperator<Integer> func2 = (x1, x2) -> x1 + x2;

        Integer result2 = func2.apply(2, 3);

        System.out.println(result2); // 5

        BinaryOperator<Integer> op = BinaryOperator.maxBy((a, b) -> (a > b) ? 1 : ((a == b) ? 0 : -1));

        System.out.println(op.apply(98, 11));

        BinaryOperator<Person> getMax = BinaryOperator.maxBy((Person p1, Person p2) -> p1.age - p2.age);

        Person person1 = new Person("Adithya", 23);
        Person person2 = new Person("Jai", 29);
        Person maxPerson = getMax.apply(person1, person2);
        System.out.println("Person with higher age : \n" + maxPerson);

        BinaryOperator<Person> getMin = BinaryOperator.minBy((Person p1, Person p2) -> p1.age - p2.age);
        Person minPerson = getMin.apply(person1, person2);
        System.out.println("Person with lower age : \n" + minPerson);
    }

}

//Person class
class Person {
    public String name;
    public Integer age;

    public Person(String name, Integer age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Name : " + name + ", Age : " + age;
    }
}
