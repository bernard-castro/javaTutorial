package collections;

import java.util.*;

public class SetExample {

    /**
     * @param args
     */
    public static void main(String[] args) {
        Set<String> set1 = new HashSet<String>();
        set1.add("hello");
        set1.add("hello");
        for (Iterator<String> iter = set1.iterator(); iter.hasNext();) {
            String s = iter.next();
            System.out.println(s);
        }

        Person p1 = new Person(0, "Bob");
        Person p2 = new Person(1, "Sue");
        Person p3 = new Person(2, "Mike");
        Person p4 = new Person(1, "Sue");

        Map<Person, Integer> map = new LinkedHashMap<Person, Integer>();

        map.put(p1, 1);
        map.put(p2, 2);
        map.put(p3, 3);
        map.put(p4, 1);

        for (Person key : map.keySet()) {
            System.out.println("key: " + key + " : map: " + map.get(key));
        }

        Set<Person> set2 = new LinkedHashSet<Person>();

        set2.add(p1);
        set2.add(p2);
        set2.add(p3);
        set2.add(p4);

        System.out.println("set2:\n" + set2);
    }

}

class Person {

    private int id;
    private String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return "{ID is: " + id + "; name is: " + name + "}";
    }

    @Override
    public int hashCode() {
//        final int prime = 31;
//        int result = 1;
//        result = prime * result + id;
//        result = prime * result + ((name == null) ? 0 : name.hashCode());
//        return result;
        return Objects.hash(id, name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null ||  getClass() != obj.getClass())
            return false;
        final Person other = (Person) obj;
        return Objects.equals(this.id, other.id) && Objects.equals(this.name, other.name);
//        if (id != other.id)
//            return false;
//        if (name == null) {
//            if (other.name != null)
//                return false;
//        } else if (!name.equals(other.name))
//            return false;
//        return true;
    }

}
