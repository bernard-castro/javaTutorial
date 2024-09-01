package tostring;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class ToStringBuilderEx {

    public static void main(String[] args) {
        Person person = new Person();
        person.expedite = true;
        person.name = "Armstrong";
        //person = null;

        System.out.println(
                ToStringBuilder.reflectionToString(person, ToStringStyle.SHORT_PREFIX_STYLE));
    }
}

class Person {

    public Boolean expedite;
    public String name;
}