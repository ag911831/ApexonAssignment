package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question11;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question11Test {

    Question11 question11 = new Question11();

    @Test
    public void testCases() {
        assertEquals(1, question11.minimumNumberInRotatedArray(new int[]{3, 4, 5, 1, 2}));
        assertEquals(0, question11.minimumNumberInRotatedArray(new int[]{4, 5, 6, 7, 0, 1, 2}));
        assertEquals(1, question11.minimumNumberInRotatedArray(new int[]{1, 2, 3, 4, 5}));
        assertEquals(1, question11.minimumNumberInRotatedArray(new int[]{2, 1}));
        assertEquals(1, question11.minimumNumberInRotatedArray(new int[]{1}));
        assertEquals(1, question11.minimumNumberInRotatedArray(new int[]{5, 1, 2, 3, 4}));
        assertEquals(1, question11.minimumNumberInRotatedArray(new int[]{2, 3, 4, 5, 1}));
        assertEquals(1, question11.minimumNumberInRotatedArray(new int[]{10, 15, 1, 3, 7}));
        assertEquals(1, question11.minimumNumberInRotatedArray(new int[]{2, 3, 4, 5, 6, 7, 8, 1}));
        assertEquals(1, question11.minimumNumberInRotatedArray(new int[]{1, 2}));
    }
}
