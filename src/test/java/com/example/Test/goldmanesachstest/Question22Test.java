package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question21;
import com.example.Test.goldmansachs.Question22;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question22Test {


    Question22 climber = new Question22();

    @Test
    public void testZeroSteps() {
        assertEquals(1, climber.totalPath(0)); // Base case: 1 way (do nothing)
    }

    @Test
    public void testOneStep() {
        assertEquals(1, climber.totalPath(1)); // [1]
    }

    @Test
    public void testTwoSteps() {
        assertEquals(2, climber.totalPath(2)); // [1+1], [2]
    }

    @Test
    public void testThreeSteps() {
        assertEquals(3, climber.totalPath(3)); // [1+1+1], [1+2], [2+1]
    }

    @Test
    public void testFourSteps() {
        assertEquals(5, climber.totalPath(4)); // [1+1+1+1], [1+1+2], [1+2+1], [2+1+1], [2+2]
    }

    @Test
    public void testLargeInput() {
        assertEquals(89, climber.totalPath(10)); // Fibonacci(11)
    }

    @Test
    public void testVeryLargeInput() {
        assertEquals(1836311903, climber.totalPath(45)); // Valid upper bound for int
    }
}
