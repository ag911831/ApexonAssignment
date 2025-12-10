package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question27;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question27Test {
    Question27 loopFinder = new Question27();

    @Test
    public void testLoopExists() {
        assertEquals(3, loopFinder.findCycle(new int[]{2, -1, 1, 2, 2}));
    }

    @Test
    public void testNoLoopDifferentDirections() {
        assertEquals(-1, loopFinder.findCycle(new int[]{-1, 2}));
    }

    @Test
    public void testSelfLoopInvalid() {
        assertEquals(-1, loopFinder.findCycle(new int[]{1, 1, 1, 1, -2}));
    }

    @Test
    public void testNegativeLoop() {
        assertEquals(2, loopFinder.findCycle(new int[]{-1, -2, -3, -4, -5, -2}));
    }

    @Test
    public void testNoLoopAllZero() {
        assertEquals(-1, loopFinder.findCycle(new int[]{0, 0, 0}));
    }
}
