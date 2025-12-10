package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question7;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Question7Test {
    Question7 trie = new Question7();

    @Test
    public void testInsertAndSearch() {
        trie.insert("apple");

        assertTrue(trie.search("apple"));   // exact word exists
        assertFalse(trie.search("app"));     // prefix only, but not full word
    }

    @Test
    public void testStartsWith() {
        trie.insert("apple");

        assertTrue(trie.prefix("app"));
        assertTrue(trie.prefix("a"));
        assertFalse(trie.prefix("b"));
    }

    @Test
    public void testInsertMultipleWords() {
        trie.insert("apple");
        trie.insert("app");
        trie.insert("bat");
        trie.insert("ball");

        assertTrue(trie.search("apple"));
        assertTrue(trie.search("app"));
        assertTrue(trie.search("bat"));
        assertTrue(trie.search("ball"));

        assertFalse(trie.search("ba"));
    }

    @Test
    public void testEmptyString() {
        trie.insert("");
        assertTrue(trie.search("")); // depending on your expected behavior
    }

    @Test
    public void testNonInsertedWord() {
        trie.insert("cat");

        assertFalse(trie.search("car"));
        assertFalse(trie.search("dog"));
        assertFalse(trie.prefix("do"));
    }
}
