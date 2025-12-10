package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question12;
import com.example.Test.goldmansachs.Question14;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Question14Test {

    Question14 obj = new Question14();

    @Test
    public void testPowerOf10() {
        assertTrue(obj.isPowerOfTen(1), "1 is 10^0");
        assertTrue(obj.isPowerOfTen(10), "10 is 10^1");
        assertTrue(obj.isPowerOfTen(100), "100 is 10^2");
        assertTrue(obj.isPowerOfTen(1000), "1000 is 10^3");

        assertFalse(obj.isPowerOfTen(0), "0 is not a power of 10");
        assertFalse(obj.isPowerOfTen(-10), "Negative numbers are not power of 10");
        assertFalse(obj.isPowerOfTen(15), "15 is not a power of 10");
        assertFalse(obj.isPowerOfTen(20), "20 is not a power of 10");
        assertFalse(obj.isPowerOfTen(101), "101 is not a power of 10");
        assertFalse(obj.isPowerOfTen(999), "999 is not a power of 10");
    }
}
