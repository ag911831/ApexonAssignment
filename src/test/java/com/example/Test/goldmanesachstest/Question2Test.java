package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question2;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class Question2Test {
    Question2 question2 = new Question2();

    @Test
    public void testBasic() {
        String[] strings = {"apple", "application", "banana", "appliance", "app"};
        String substring = "app";
        String expected = "application";
        assertEquals(expected, question2.solution(strings, substring));
    }

    @Test
    public void testSubstringAtStart() {
        String[] strings = {"dog", "cat", "cow", "catalog", "caterpillar"};
        String substring = "cat";
        String expected = "caterpillar";
        assertEquals(expected, question2.solution(strings, substring));
    }

    @Test
    public void testSubstringNotFound() {
        String[] strings = {"dog", "cat", "cow"};
        String substring = "bird";
        String expected = "";
        assertEquals(expected, question2.solution(strings, substring));
    }

    @Test
    public void testMultipleSameLength() {
        String[] strings = {"testcase", "testing", "tester"};
        String substring = "test";
        String expected = "testcase";
        assertEquals(expected, question2.solution(strings, substring));
    }

    @Test
    public void testEmptyArray() {
        String[] strings = {};
        String substring = "any";
        String expected = "";
        assertEquals(expected, question2.solution(strings, substring));
    }
}
