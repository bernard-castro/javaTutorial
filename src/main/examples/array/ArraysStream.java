package array;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ArraysStream {

    public static void main(String[] args) {

        String statusesToPickedUp = Arrays.stream(ActionType.values())
                .map((s) -> "\"" + s + "\"").collect(Collectors.joining(", "));

        List<String> enumNames = Stream.of(ActionType.values())
                .map(ActionType::name)
                .collect(Collectors.toList());
    }
}
