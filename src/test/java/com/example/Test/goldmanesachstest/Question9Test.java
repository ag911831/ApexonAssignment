package com.example.Test.goldmanesachstest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.Test.goldmansachs.Question9;
import org.junit.jupiter.api.Test;


public class Question9Test {

Question9 question9 = new Question9();
    @Test
    public void testTypicalCase() {
        String s = "the quick brown the quick brown the frog";
        assertEquals(2, question9.finMinimumDistanceBetweenTwoWords(s, "quick", "frog"));
    }

    @Test
    public void testWordsWithDistance() {
        String s = "the quick brown the slow frog";
        assertEquals(3, question9.finMinimumDistanceBetweenTwoWords(s, "quick", "frog")); // "brown the slow" between
    }

    @Test
    public void testWordsAdjacent() {
        String s = "frog quick";
        assertEquals(0, question9.finMinimumDistanceBetweenTwoWords(s, "quick", "frog"));
    }

    @Test
    public void testWordsNotPresent() {
        String s = "the quick brown fox jumps";
        assertEquals(-1, question9.finMinimumDistanceBetweenTwoWords(s, "quick", "frog"));
    }

    @Test
    public void testWordsSame() {
        String s = "quick quick quick";
        assertEquals(-1, question9.finMinimumDistanceBetweenTwoWords(s, "quick", "quick"));
    }

    @Test
    public void testMultipleOccurrences() {
        String s = "frog quick frog quick frog";
        // shortest distance between quick and frog is 0 again (adjacent words)
        assertEquals(0, question9.finMinimumDistanceBetweenTwoWords(s, "quick", "frog"));
    }

    @Test
    public void testEmptyString() {
        String s = "";
        assertEquals(-1, question9.finMinimumDistanceBetweenTwoWords(s, "quick", "frog"));
    }


}
