package stream;

import java.util.Optional;

public class TrueFalseOptional {

    public static void main(String[] args) {
        Integer integer = Integer.valueOf(60);
        boolean result = isNumberFound(integer);
        System.out.println(result);

        integer = Integer.valueOf(62);
        result = isNumberFound(integer);
        System.out.println(result);
    }

    public static boolean isNumberFound(Integer integer) {
        return Optional.ofNullable(integer)
                .map(i -> i == 60 )
                .orElse(false);
    }
}
