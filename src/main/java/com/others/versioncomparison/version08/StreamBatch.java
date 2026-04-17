package com.others.versioncomparison.version08;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamBatch {

    public static void main(String[] args) {
        // Fetching All FulfillmentOrderIds
        List<String> fulfillmentOrderIdlist = new ArrayList<>();
        fulfillmentOrderIdlist.add("01");
        fulfillmentOrderIdlist.add("02");
        fulfillmentOrderIdlist.add("03");
        fulfillmentOrderIdlist.add("04");
        fulfillmentOrderIdlist.add("05");
        fulfillmentOrderIdlist.add("06");
        fulfillmentOrderIdlist.add("07");
        fulfillmentOrderIdlist.add("08");
        fulfillmentOrderIdlist.add("09");
        fulfillmentOrderIdlist.add("10");
        fulfillmentOrderIdlist.add("11");
        fulfillmentOrderIdlist.add("12");
        fulfillmentOrderIdlist.add("13");
        fulfillmentOrderIdlist.add("14");
        fulfillmentOrderIdlist.add("15");

        // Streaming based on Batch Size
        streamBatch(fulfillmentOrderIdlist, 5).forEach((partialFulfillmentIds) -> {
            // Querying ActivateOrderTransactionRecords By Criteria
            String fulfillmentOrderIds = partialFulfillmentIds.stream().collect(Collectors.joining(", "));
            String queryCriteria = "in(refEntityId,(" + fulfillmentOrderIds + "))";
            System.out.println("queryCriteria: " + queryCriteria);
        });
    }

    /**
     *
     * @param source
     * @param length
     * @param <T>
     * @return
     */
    private static <T> Stream<List<T>> streamBatch(List<T> source, int length) {
        if (length <= 0)
            throw new IllegalArgumentException("length = " + length);
        int size = source.size();
        if (size <= 0)
            return Stream.empty();
        int fullChunks = (size - 1) / length;
        return IntStream.range(0, fullChunks + 1).mapToObj(
                n -> source.subList(n * length, n == fullChunks ? size : (n + 1) * length));
    }
}
