package com.others.versioncomparison.version04.regex;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class StringMatcherTest {

    private StringMatcher sm;

    @BeforeEach
    public void setup() {
        sm = new StringMatcher();
    }

    @Test
    public void testIsTrueVersion1() {
        assertTrue(sm.isTrueVersion1("true"));
        assertFalse(sm.isTrueVersion1("true2"));
        assertFalse(sm.isTrueVersion1("True"));
    }

    @Test
    public void testIsTrueVersion2() {
        assertTrue(sm.isTrueVersion2("true"));
        assertFalse(sm.isTrueVersion2("true2"));
        assertTrue(sm.isTrueVersion2("True"));
    }

    @Test
    public void testIsTrueOrYes() {
        assertTrue(sm.isTrueOrYes("true"));
        assertTrue(sm.isTrueOrYes("yes"));
        assertTrue(sm.isTrueOrYes("Yes"));
        assertFalse(sm.isTrueOrYes("no"));
    }

    @Test
    public void testContainsTrue() {
        assertTrue(sm.containsTrue("thetruewithin"));
    }

    @Test
    public void testIsThreeLetters() {
        assertTrue(sm.isThreeLetters("abc"));
        assertFalse(sm.isThreeLetters("abcd"));
    }

    @Test
    public void testisNoNumberAtBeginning() {
        assertTrue(sm.isNoNumberAtBeginning("abc"));
        assertFalse(sm.isNoNumberAtBeginning("1abcd"));
        assertTrue(sm.isNoNumberAtBeginning("a1bcd"));
        assertTrue(sm.isNoNumberAtBeginning("asdfdsf"));
    }

    @Test
    public void testisIntersection() {
        assertTrue(sm.isIntersection("1"));
        assertFalse(sm.isIntersection("abcksdfkdskfsdfdsf"));
        assertTrue(sm.isIntersection("skdskfjsmcnxmvjwque484242"));
    }

    @Test
    public void testLessThenThreeHundred() {
        assertTrue(sm.isLessThenThreeHundred("288"));
        assertFalse(sm.isLessThenThreeHundred("3288"));
        assertFalse(sm.isLessThenThreeHundred("328 8"));
        assertTrue(sm.isLessThenThreeHundred("1"));
        assertTrue(sm.isLessThenThreeHundred("99"));
        assertFalse(sm.isLessThenThreeHundred("300"));
    }
}
