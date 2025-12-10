package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question24;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Question24Test {
    
    Question24 PalindromeFinder = new Question24();
    @Test
    public void testExampleCase() {
        String result = PalindromeFinder.longestPlaindrome("forgeeksskeegfor");
        assertEquals("geeksskeeg", result);

    }

    @Test
    public void testSingleCharacter() {
        String result = PalindromeFinder.longestPlaindrome("a");
        assertEquals("a", result);

    }

    @Test
    public void testNoPalindrome() {
        String result = PalindromeFinder.longestPlaindrome("abcd");
        assertEquals("a", result);
    }

    @Test
    public void testEntireStringPalindrome() {
        String result = PalindromeFinder.longestPlaindrome("madam");
        assertEquals("madam", result);
    }

    @Test
    public void testEvenLengthPalindrome() {
        String result = PalindromeFinder.longestPlaindrome("abccba");
        assertEquals("abccba", result);
        
    }

    @Test
    public void testMultiplePalindromes() {
        String result = PalindromeFinder.longestPlaindrome("babad");
        // Could be "bab" or "aba" depending on algorithm
        assertTrue(result.equals("bab") || result.equals("aba"));
    }

    @Test
    public void testEmptyString() {
        String result = PalindromeFinder.longestPlaindrome("");
        assertEquals("", result);
    }

    @Test
    public void testNullInput() {
        String result = PalindromeFinder.longestPlaindrome(null);
        assertEquals("", result);

    }

    @Test
    public void testPalindromeWithSpaces() {
        String result = PalindromeFinder.longestPlaindrome("a man a plan a canal panama");
        assertEquals(" a ", result); // longest substring (spaces count)
    }
}
