package jackson;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.*;
import jackson.User.Gender;
import jackson.User.Name;

public class StreamingAPI {

    static void main(String[] args) throws
            IOException {
        StreamingAPI sApi = new StreamingAPI();
        sApi.raw();
        sApi.parsing();
    }

    private void raw() throws IOException {

        JsonFactory f = new JsonFactory();
        JsonGenerator g = f.createGenerator(new File(".\\resource", "user-streaming-api-raw.json"),
                JsonEncoding.UTF8);

        g.writeStartObject();

        g.writeObjectFieldStart("name");
        g.writeStringField("first", "Joe");
        g.writeStringField("last", "Sixpack");
        g.writeEndObject(); // for field 'name'
        g.writeStringField("gender", Gender.MALE.toString());
        g.writeBooleanField("verified", false);
        g.writeStringField("userImage", "Rm9vYmFyIQ=="); // no 'writeBinaryField' (yet?)
        // byte[] binaryData = ...;
        // g.writeBinary(binaryData);
        g.writeArrayFieldStart("messages");
        g.writeString("msg 1");
        g.writeString("msg 2");
        g.writeString("msg 3");
        g.writeEndArray();

        g.writeEndObject();
        g.close(); // important: will force flushing of output, close underlying
        // output stream
    }

    private void parsing() throws IOException {
        JsonFactory f = new JsonFactory();
        JsonParser jp = f.createParser(new File(".\\resource", "user.json"));
        User user = new User();
        jp.nextToken(); // will return JsonToken.START_OBJECT (verify?)
        while (jp.nextToken() != JsonToken.END_OBJECT) {
            String fieldname = jp.currentName();
            jp.nextToken(); // move to value, or START_OBJECT/START_ARRAY
            if ("name".equals(fieldname)) { // contains an object
                Name name = new Name();
                while (jp.nextToken() != JsonToken.END_OBJECT) {
                    String namefield = jp.currentName();
                    jp.nextToken(); // move to value
                    if ("first".equals(namefield)) {
                        name.setFirst(jp.getText());
                    } else if ("last".equals(namefield)) {
                        name.setLast(jp.getText());
                    } else {
                        throw new IllegalStateException("Unrecognized field '"
                                + fieldname + "'!");
                    }
                }
                user.setName(name);
            } else if ("gender".equals(fieldname)) {
                user.setGender(Gender.valueOf(jp.getText()));
            } else if ("verified".equals(fieldname)) {
                user.setVerified(jp.getCurrentToken() == JsonToken.VALUE_TRUE);
            } else if ("userImage".equals(fieldname)) {
                user.setUserImage(jp.getBinaryValue());
            } else if ("messages".equals(fieldname)) {
                List<String> m = new ArrayList<String>();
                while (jp.nextToken() != JsonToken.END_ARRAY) {
                    System.out.println(jp.getText());
                    m.add(jp.getText());
                }
                user.setMessages(m.toArray(new String[]{}));
            } else {
                throw new IllegalStateException("Unrecognized field '"
                        + fieldname + "'!");
            }
        }
        jp.close(); // ensure resources get cleaned up timely and properly
        System.out.println(user);
    }
}
