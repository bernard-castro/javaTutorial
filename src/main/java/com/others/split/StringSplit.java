package com.others.split;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class StringSplit {

    @Test
    public void test() {
        String example = "Mary;Thomas:Jane-Kate";
        String[] expectedArray = new String[]{"Mary", "Thomas", "Jane", "Kate"};
        String[] names = example.split("[;:-]");
        assertEquals(4, names.length);
        assertArrayEquals(expectedArray, names);
    }
}
