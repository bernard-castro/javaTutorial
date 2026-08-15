package jackson;

import java.io.File;
import java.io.IOException;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class DataBindingGenerics {

    static void main(String[] args) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        Map<String, User> result = mapper.readValue(new File(".\\resource", "user.json"), new TypeReference<Map<String, User>>() {
        });

        mapper.writeValue(new File(".\\resource", "user-data-binding-generics.json"), result);

    }

}
