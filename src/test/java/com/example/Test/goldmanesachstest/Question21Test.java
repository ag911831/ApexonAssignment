package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question21;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question21Test {

    Question21 FractionAddition = new Question21();
    @Test
    public void testSimpleAddition() {
        assertEquals("1/1", FractionAddition.addNumber(1, 2, 1, 2));
    }

    @Test
    public void testDifferentDenominators() {
        assertEquals("5/6", FractionAddition.addNumber(1, 2, 1, 3), "1/2 + 1/3 = 5/6");
    }

    @Test
    public void testWholeNumberResult() {
        assertEquals("2/1", FractionAddition.addNumber(3, 4, 5, 4), "3/4 + 5/4 = 2/1");
    }

    @Test
    public void testNegativeFraction() {
        assertEquals("1/4", FractionAddition.addNumber(1, 2, -1, 4), "1/2 + (-1/4) = 1/4");
    }

    @Test
    public void testZeroNumerator() {
        assertEquals("1/3", FractionAddition.addNumber(0, 1, 1, 3), "0 + 1/3 = 1/3");
    }

    @Test
    public void testZeroDenominator() {
        assertEquals("Error: Denominator cannot be zero.", FractionAddition.addNumber(1, 0, 1, 2), "Invalid denominator");
    }

    @Test
    public void testLargeNumbers() {
        assertEquals("101/100", FractionAddition.addNumber(1, 100, 1, 1), "1/100 + 1/1 = 101/100");
    }
}
