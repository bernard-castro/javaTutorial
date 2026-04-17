package com.others.versioncomparison.version08.splititerator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;

public class SplitIteratorExample {

    public static void main(String[] args) {
        // Create a new Collection type; in this case an ArrayList
        Collection<Person> people = new ArrayList<Person>();

        // Add some people using Person objects
        people.add(new Person("Jane", "Doe", "Ireland"));
        people.add(new Person("Joe", "Doe", "England"));
        people.add(new Person("John", "Doe", "Scotland"));
        people.add(new Person("Julie", "Doe", "Wales"));
        people.add(new Person("Jerry", "Doe", "France"));
        people.add(new Person("Jim", "Doe", "Italy"));

        // simple iterator example
        Iterator<Person> peopleIterator = people.iterator();
        while (peopleIterator.hasNext()) {
            Person person = peopleIterator.next();
            System.out.println("Hello " + person.getFirst_name() + " " + person.getLast_name()
                    + " from " + person.getCountry());
        }

        Spliterator<Person> peopleSpliterator = people.spliterator();
        System.out.println(" " + peopleSpliterator.characteristics());
        System.out.println("peopleSpliterator.estimateSize(): " + peopleSpliterator.estimateSize());
        System.out.println("people.size(): " + people.size());

        System.out.println("-----------------------");

        Spliterator<Person> newPartition = peopleSpliterator.trySplit();
        System.out.println("newPartition.estimateSize(): " + newPartition.estimateSize());
        newPartition.forEachRemaining(person -> {
            System.out.println("Hello " + person.getFirst_name() + " " + person.getLast_name()
                    + " from " + person.getCountry());
        });
        System.out.println("peopleSpliterator.estimateSize(): " + peopleSpliterator.estimateSize());
        System.out.println("people.size(): " + people.size());

        System.out.println("-----------------------");

        peopleSpliterator.forEachRemaining(person -> {
            System.out.println("Hello " + person.getFirst_name() + " " + person.getLast_name()
                    + " from " + person.getCountry());
        });
        System.out.println("peopleSpliterator.estimateSize(): " + peopleSpliterator.estimateSize());
        System.out.println("people.size(): " + people.size());
    }

}
