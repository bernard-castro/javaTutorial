package lombok.value;

public class ValueEx {

    public static void main(String[] args) {
        Person person = Person.of("Juan", "Luna", "111-22-3333");
        System.out.println(person.toString());
    }

}
