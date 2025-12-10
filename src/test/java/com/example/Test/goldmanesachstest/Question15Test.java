package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question15;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Question15Test {
    Question15 obj = new Question15();

    @Test
    public void testMultipleStudents() {
        String[][] data = {
                {"John", "80"},
                {"John", "100"},
                {"Alice", "90"},
                {"Alice", "100"},
                {"Bob", "60"}
        };
        assertEquals(95.0, obj.maximumAverageMarks(data), 0.001);
    }

    @Test
    public void testSingleStudentMultipleScores() {
        String[][] data = {
                {"Alice", "100"},
                {"Alice", "90"},
                {"Alice", "95"}
        };
        assertEquals(95.0, obj.maximumAverageMarks(data), 0.001);
    }

    @Test
    public void testSingleStudentSingleScore() {
        String[][] data = {
                {"Bob", "75"}
        };
        assertEquals(75.0, obj.maximumAverageMarks(data), 0.001);
    }

    @Test
    public void testAllSameScores() {
        String[][] data = {
                {"A", "80"},
                {"B", "80"},
                {"C", "80"},
                {"D", "80"}
        };
        assertEquals(80.0, obj.maximumAverageMarks(data), 0.001);
    }

    @Test
    public void testNegativeMarks() {
        String[][] data = {
                {"A", "-10"},
                {"B", "-20"},
                {"B", "-10"},
                {"A", "-30"}
        };
        assertEquals(-15.0, obj.maximumAverageMarks(data), 0.001);
    }

    @Test
    public void testZerosAndPositives() {
        String[][] data = {
                {"A", "0"},
                {"A", "0"},
                {"B", "0"},
                {"B", "10"}
        };
        assertEquals(5.0, obj.maximumAverageMarks(data), 0.001);
    }

    @Test
    public void testTieOnAverage() {
        String[][] data = {
                {"A", "50"},
                {"A", "70"},
                {"B", "60"},
                {"B", "60"}
        };
        // Both A and B have avg 60. Return should still be 60
        assertEquals(60.0, obj.maximumAverageMarks(data), 0.001);
    }

    @Test
    public void testEmptyInput() {
        String[][] data = {};
        assertThrows(Exception.class, () -> {
            obj.maximumAverageMarks(data);
        });
    }

    @Test
    public void testNullScoreShouldThrowException() {
        String[][] data = {
                {"A", ""}
        };

        assertThrows(NumberFormatException.class, () -> {
            obj.maximumAverageMarks(data);
        });
    }

    @Test
    public void testInvalidNumberFormat() {
        String[][] data = {
                {"A", "95"},
                {"B", "abc"}
        };

        assertThrows(NumberFormatException.class, () -> {
            obj.maximumAverageMarks(data);
        });
    }
}


