package com.others.versioncomparison.version10;

import java.util.ArrayList;
import java.util.List;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;


public class Java10Ex {
    // Unmodifiable Collections

    List<Integer> someIntList;

    // copyOf
    @Test
    //@Test(expected = UnsupportedOperationException.class)
    public void whenModifyCopyOfList_thenThrowsException() {
        someIntList = List.of(1, 2);
//        someIntList.add(3);
        List<Integer> copyList = List.copyOf(someIntList);
//        copyList.add(3);
        someIntList = new ArrayList<>();
        copyList = new ArrayList<>();
    }

    // toUnmodifiable*()
    @Test()
    public void whenModifyToUnmodifiableList_thenThrowsException() {
        someIntList = List.of(1, 2, 3);
        List<Integer> evenList = someIntList.stream()
                .filter(i -> i % 2 == 0)
                .toList();
        assertThrows(UnsupportedOperationException.class, () -> evenList.add(4));
    }

    // Optional*.orElseThrow()
    @Test
    public void whenListContainsInteger_OrElseThrowReturnsInteger() {
        someIntList = List.of(1, 2, 3, 4);
        Integer firstEven = someIntList.stream()
                .filter(i -> i % 2 == 0)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Nothing"));
        is(firstEven).equals(Integer.valueOf(4));
        someIntList = List.of(1, 3);
        Integer firstEven2;
        try {
            firstEven2 = someIntList.stream()
                    .filter(i -> i % 2 == 0)
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Nothing"));
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

}
