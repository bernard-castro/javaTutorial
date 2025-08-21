package optional;

import java.util.Optional;

public class Person {
    private String name;
    private int age;
    private String password;
    private Info info;

    public Person(String name, int age) {
    	this.name = name;
    	this.age = age;
    }

    public Optional<String> getName() {
        return Optional.ofNullable(name);
    }

    public Optional<Integer> getAge() {
        return Optional.ofNullable(age);
    }

    public Optional<String> getPassword() {
        return Optional.ofNullable(password);
    }

    public Info getInfo() {
        return info;
    }

    public void setInfo(Info info) {
        this.info = info;
    }

    public Info createInfo() {
        info = new Info();
        return getInfo();
    }

    public class Info {
        private Address address;


        public Address getAddress() {
            return address;
        }

        public void setAddress(Address address) {
            this.address = address;
        }

        public Address createAddress() {
            address = new Address();
            return getAddress();
        }
        class Address {
            private String street;

            public String getStreet() {
                return street;
            }

            public void setStreet(String street) {
                this.street = street;
            }
        }
    }
}