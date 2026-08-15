package com.others.versioncomparison.version16;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamToList {
    static void main() {
        List<String> integersAsString = Arrays.asList("1", "2", "3");
        List<Integer> intsCollectors = integersAsString.stream().map(Integer::parseInt).collect(Collectors.toList());
        System.out.println(intsCollectors);
        List<Integer> intsEquivalent = integersAsString.stream().map(Integer::parseInt).toList();
        System.out.println(intsEquivalent);
    }
}
