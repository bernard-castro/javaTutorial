package annotations.jsonconverter;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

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
