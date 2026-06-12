package optional;

import java.util.Objects;
import java.util.Optional;

import org.junit.jupiter.api.Test;

public class OptionalNullExample {

    @Test
    public void whenCreatesEmptyOptional_thenCorrect() {
        SomeObject someObject = new SomeObject();
//		someObject.setAttribute1("att1");
        String value = Optional.ofNullable(someObject)
                .filter(o -> Objects.nonNull(someObject))
                .map(SomeObject::getAttribute1)
//				.filter(a -> Objects.nonNull(a))
                .orElseGet(null);
        System.out.println("value: " + value);
    }

    class SomeObject {
        String attribute1;

        public String getAttribute1() {
            return attribute1;
        }

        public void setAttribute1(String attribute1) {
            this.attribute1 = attribute1;
        }
    }

}
