package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question16;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question16Test {


    Question16 q = new Question16();

    @Test
    public void testMostFrequentIpBasic() {
        String[] logs = {
                "192.168.1.1 user1",
                "10.As.0.1 user2",
                "192.168.1.1 user3",
                "172.16.0.1 user4",
                "10.0.0.1 user5",
                "192.168.1.1 user6"
        };
        assertEquals("192.168.1.1", q.findMaxIpAdress(logs));
    }

    @Test
    public void testSingleIp() {
        String[] logs = {
                "127.0.0.1 login"
        };
        assertEquals("127.0.0.1", q.findMaxIpAdress(logs));
    }

    @Test
    public void testTieBetweenIps() {
        String[] logs = {
                "10.0.0.1 a",
                "192.168.1.1 b",
                "10.0.0.1 c",
                "192.168.1.1 d"
        };
        // Lexicographically smaller IP will be returned if we break ties that way
        assertEquals("10.0.0.1", q.findMaxIpAdress(logs));
    }

    @Test
    public void testWithEmptyLinesAndSpaces() {
        String[] logs = {
                "  ",
                "",
                "192.168.0.1 login",
                null,
                "192.168.0.1 browse"
        };
        assertEquals("192.168.0.1", q.findMaxIpAdress(logs));
    }

    @Test
    public void testNoValidEntries() {
        String[] logs = {
                "  ",
                "",
                null
        };
        assertEquals("", q.findMaxIpAdress(logs));
    }

    @Test
    public void testEmptyInputArray() {
        String[] logs = {};
        assertEquals("", q.findMaxIpAdress(logs));
    }

    @Test
    public void testNullInputArray() {
        assertEquals("", q.findMaxIpAdress(null));
    }

    @Test
    public void testMultipleSpacesBetweenIpAndText() {
        String[] logs = {
                "192.168.1.1       something",
                "192.168.1.1         again"
        };
        assertEquals("192.168.1.1", q.findMaxIpAdress(logs));
    }
}


