package optional;

import java.util.Optional;

public class OfNullable {

    public static void main(String[] args) {
        Person person = new Person("SomeName", 20);
        boolean result = hasStreet(person);
        System.out.println("result1: " +  result);
        Person.Info info = person.createInfo();
        result = hasStreet(person);
        System.out.println("result2: " +  result);
        Person.Info.Address address = info.createAddress();
        result = hasStreet(person);
        System.out.println("result3: " +  result);
        address.setStreet("Capinpin Avenue");
        result = hasStreet(person);
        System.out.println("result4: " +  result);
    }

    public static boolean hasStreet(Person person) {
        return Optional.ofNullable(person)
                .map(Person::getInfo)
                .map(Person.Info::getAddress)
                .map(Person.Info.Address::getStreet)
                .isPresent();

    }
}
