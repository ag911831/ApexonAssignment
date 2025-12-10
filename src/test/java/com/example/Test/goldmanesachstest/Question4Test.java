package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question4;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question4Test {
    Question4 question4 = new Question4();
    @Test
    public void converterTest(){
        int[] result = {-1,-1};
        String input = "LD";
        assertArrayEquals(result,question4.solution(input));
    }
    public void test2(){

    }
}
