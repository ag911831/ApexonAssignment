package com.example.Test.goldmanesachstest;


import com.example.Test.goldmansachs.Question1;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question1Test {
    Question1 question1 = new Question1();

    @Test
    public void testEmptyString() {
        assertEquals("", question1.Solution(""));
    }

    @Test
    public void testSingleChar() {
        assertEquals("a1", question1.Solution("a"));
    }

    @Test
    public void testAllUniqueChars() {
        assertEquals("a1b1c1", question1.Solution("abc"));
    }

    @Test
    public void testRepeatedChars() {
        assertEquals("a3b2c1", question1.Solution("aaabbc"));
    }

    @Test
    public void testLongerString() {
        assertEquals("a4b1c5d2", question1.Solution("aaaabcccccdd"));
    }


}
