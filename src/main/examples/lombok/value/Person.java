package lombok.value;

import lombok.Value;

@Value(staticConstructor="of")
public class Person {

    String firstname;
    String lastname;
    String ssn;
}