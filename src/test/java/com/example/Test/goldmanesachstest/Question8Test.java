package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question8;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class Question8Test {
    @Test
    public void Test() {
        Question8 obj = new Question8();

        assertEquals('i', obj.nonReapeatinCharactor("quickquack"));
        assertEquals('u', obj.nonReapeatinCharactor("bubble"));
        assertEquals('t', obj.nonReapeatinCharactor("the frog"));
        assertNull(obj.nonReapeatinCharactor("aabbcc"));  // no non-repeating chars
        assertEquals('a', obj.nonReapeatinCharactor("a"));
        assertEquals(' ', obj.nonReapeatinCharactor("abc abc"));

    }
}
