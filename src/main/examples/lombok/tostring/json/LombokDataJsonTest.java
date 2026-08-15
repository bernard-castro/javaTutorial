package lombok.tostring.json;

import java.io.IOException;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

public class LombokDataJsonTest {

    @Test
    public void withFruitJSON_thenDeserializeSucessfully() throws IOException {
        String json = "{\"name\":\"Apple\",\"id\":101}";

        Fruit fruit = new ObjectMapper().readValue(json, Fruit.class);
        assertEquals(new Fruit("Apple", 101), fruit);
    }

    @Test
    public void withFruitObject_thenSerializeSucessfully() throws IOException {
        Fruit fruit = Fruit.builder()
                .id(101)
                .name("Apple")
                .build();

        String json = new ObjectMapper().writeValueAsString(fruit);
        assertEquals("{\"name\":\"Apple\",\"id\":101}", json);
    }
}
