package jackson;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class FullDataBinding {

    static void main(String[] args) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File(".\\resource", "user.json");
        User user = mapper.readValue(file, User.class);
        System.out.println(user);
        mapper.writeValue(new File(".\\resource", "user-full-data-binding.json"), user);
    }

}
