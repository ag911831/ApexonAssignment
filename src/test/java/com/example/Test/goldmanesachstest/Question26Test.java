package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question26;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question26Test {



         Question26 solver = new Question26();

        @Test
        public void testSmallCases() {
            // Example from problem: n=4, k=2 → Winner = 1
            assertEquals(1, solver.findthelast(4, 2));
            assertEquals(1, solver.findWinner(4, 2));
        }

        @Test
        public void testKEqualsOne() {
            // When k=1, the last person is always the last one (n)
            assertEquals(10, solver.findthelast(10, 1));
            assertEquals(10, solver.findWinner(10, 1));
        }

        @Test
        public void testDifferentKSizes() {
            assertEquals(4, solver.findthelast(5, 3));  // Known Josephus(5,3)=4
            assertEquals(4, solver.findWinner(5, 3));

            assertEquals(7, solver.findthelast(7, 2));  // Known Josephus(7,2)=7
            assertEquals(7, solver.findWinner(7, 2));

            assertEquals(1, solver.findthelast(6, 5));  // Known Josephus(6,5)=1
            assertEquals(1, solver.findWinner(6, 5));
        }

        @Test
        public void testLargerCase() {
            // Random larger test to verify performance and consistency
            assertEquals(
                    solver.findthelast(20, 7),
                    solver.findWinner(20, 7),
                    "Both iterative and recursive methods should return same winner"
            );
        }

        @Test
        public void testEdgeCases() {
            // Only one student → always winner = 1
            assertEquals(1, solver.findthelast(1, 5));
            assertEquals(1, solver.findWinner(1, 5));

            // Two students, k=1 → last one is 2
            assertEquals(2, solver.findthelast(2, 1));
            assertEquals(2, solver.findWinner(2, 1));
        }
}
