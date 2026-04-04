package optional;

import java.util.Optional;
import java.util.UUID;

public class OptionalFilterMap {

    public static void main(String[] args) {
        new OptionalFilterMap().testFilterMap();
    }

    private void testFilterMap() {
        SomeEntity someEntity = new SomeEntity();
        boolean result = Optional.ofNullable(someEntity.getSomeObject())
                .filter(o -> o.getType() == "someType")
                .map(o -> o.getUuid() != null)
                .orElse(false);
        System.out.println("result: " + result);
    }

    private class SomeEntity {
        SomeObject someObject = new SomeObject();
        public SomeObject getSomeObject() {
            return someObject;
        }
    }

    private class SomeObject {
        public String getType() {
            return type;
        }

        private String type = "someType";
        private UUID uuid = UUID.randomUUID();

        public UUID getUuid() {
            return uuid;
        }
    }
}
