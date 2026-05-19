package stream;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FlatMapEx {

    static void main(String[] args) {

        List<String> myList = Stream.of("a", "b").map(String::toUpperCase).collect(Collectors.toList());
        assertEquals(Arrays.asList("A", "B"), myList);

        List<List<String>> list = Arrays.asList(List.of("a"), List.of("b"));
        System.out.println(list);

        System.out.println(list.stream().flatMap(Collection::stream).collect(Collectors.toList()));

    }
}
