package annotations.jsonconverter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AnnotationTest {

    // https://www.baeldung.com/java-custom-annotation

    @Test
    public void givenObjectSerializedThenTrueReturned() throws JsonSerializationException {
        Person person = new Person("prince", "nelson", "34", "Los Angeles, California");
        ObjectToJsonConverter serializer = new ObjectToJsonConverter();
        String jsonString = serializer.convertToJson(person);
        assertEquals(
                "{\"personAge\":\"34\",\"firstName\":\"Prince\",\"lastName\":\"Nelson\"}",
                jsonString);
    }
}
