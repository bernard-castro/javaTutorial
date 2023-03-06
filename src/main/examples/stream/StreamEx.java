package stream;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamEx {
    public static void main(String[] args) {
        Stream<String> streamEmpty = Stream.empty();
        System.out.println("streamEmpty: " + streamEmpty.map(String::toString).collect(Collectors.toList()));

        Collection<String> collection = Arrays.asList("a", "b", "c");
        Stream<String> streamOfCollection = collection.stream();
        System.out.println("\nstreamOfCollection: " + streamOfCollection.map(String::toString).collect(Collectors.toList()));

        Stream<String> streamOfArray = Stream.of("a", "b", "c");
        System.out.println("\nstreamOfArray: " + streamOfArray.map(String::toString).collect(Collectors.toList()));

        String[] arr = new String[]{"a", "b", "c"};
        Stream<String> streamOfArrayFull = Arrays.stream(arr);
        System.out.println("\nstreamOfArrayFull: " + streamOfArrayFull.map(String::toString).collect(Collectors.toList()));
        Stream<String> streamOfArrayPart = Arrays.stream(arr, 1, 3);
        System.out.println("streamOfArrayPart: " + streamOfArrayPart.map(String::toString).collect(Collectors.toList()));

        Stream<String> streamBuilder =
                Stream.<String>builder().add("a").add("b").add("c").build();
        System.out.println("\nstreamBuilder: " + streamBuilder.map(String::toString).collect(Collectors.toList()));

        Stream<String> streamGenerated =
                Stream.generate(() -> "element").limit(10);
        System.out.println("\nstreamGenerated: " + streamGenerated.map(String::toString).collect(Collectors.toList()));

        Stream<Integer> streamIterated = Stream.iterate(40, n -> n + 2).limit(20);
        System.out.println("\nstreamIterated: " + streamIterated.map(i->i.toString()).collect(Collectors.toList()));







    }
}
