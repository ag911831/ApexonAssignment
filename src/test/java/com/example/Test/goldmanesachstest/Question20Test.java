package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question20;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question20Test {
    Question20 test = new Question20();
    @Test
    public void testNormalCase() {
        assertEquals("dddd", test.maxLength("aaabbcccddddee"));
    }

    @Test
    public void testSingleChar() {
        assertEquals("a", test.maxLength("a"));
    }

    @Test
    public void testEmptyString() {
        assertEquals("", test.maxLength(""));
    }

    @Test
    public void testNoRepeats() {
        assertEquals("a", test.maxLength("abcde"));
    }

    @Test
    public void testAllPairs() {
        assertEquals("aa", test.maxLength("aabbccdd"));
    }

    @Test
    public void testLongestAtStart() {
        assertEquals("zzzz", test.maxLength("zzzzxyyyzz"));
    }

    @Test
    public void testLongestInMiddle() {
        assertEquals("yyy", test.maxLength("xxyyyzzz"));
    }

    @Test
    public void testLongestAtEnd() {
        assertEquals("zzzz", test.maxLength("xxxyyyzzzz"));
    }

    @Test
    public void testCaseSensitive() {
        assertEquals("BBB", test.maxLength("AaaBBBcc"));
    }

    @Test
    public void testNumericCharacters() {
        assertEquals("2222", test.maxLength("1112222333"));
    }
}
