package util;

import java.util.Optional;

public class OptionalEx {

    public static void main(String[] args) {
        //String requestId1 = "1";
        String requestId1 = null;
        String requestId2 = "2";
        String val = Optional.ofNullable(requestId1).orElse(requestId2);
        System.out.printf("val: %s", val);
    }
}
