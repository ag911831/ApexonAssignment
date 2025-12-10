package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question12;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question12Test {
    Question12 q = new Question12();

    @Test
    public void testSamePosition() {
        assertEquals("YES 0", q.isReachingisPossiable(new int[]{4, 4}, new int[]{4, 4}), "Same position should be 0 steps");
    }

    @Test
    public void testReachableInOneStep() {
        assertEquals("YES 1", q.isReachingisPossiable(new int[]{4, 4}, new int[]{7, 7}), "Same diagonal, 1 step");
        assertEquals("YES 1", q.isReachingisPossiable(new int[]{3, 3}, new int[]{1, 5}), "Same diagonal, 1 step");
    }

    @Test
    public void testReachableInTwoSteps() {
        assertEquals("YES 2", q.isReachingisPossiable(new int[]{4, 4}, new int[]{5, 7}), "Reachable in 2 steps");
        assertEquals("YES 2", q.isReachingisPossiable(new int[]{2, 3}, new int[]{5, 5}), "Reachable in 2 steps");
    }

    @Test
    public void testUnreachable() {
        assertEquals("NO", q.isReachingisPossiable(new int[]{1, 1}, new int[]{2, 3}), "Unreachable positions");
        assertEquals("NO", q.isReachingisPossiable(new int[]{4, 4}, new int[]{5, 6}), "Unreachable due to color difference");
    }
}
