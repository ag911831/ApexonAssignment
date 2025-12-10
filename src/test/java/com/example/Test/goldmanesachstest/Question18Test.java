package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question18;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question18Test {
    Question18 finder = new Question18();

    @Test
    public void  test(){

    int[] arr1 = {1, 2, 3, 4};
    assertEquals(0, finder.findInteger(arr1));

    // Test case 2: missing number is 1
    int[] arr2 = {0,2, 3, 4};
    assertEquals(1, finder.findInteger(arr2));

    // Test case 3: missing number is 5
    int[] arr3 = {0,1, 2, 3, 4};
    assertEquals(5, finder.findInteger(arr3));

    // Test case 4: missing number in a bigger array
    int[] arr4 = {0,1, 2, 3, 4, 6, 7, 8, 9, 10};
    assertEquals(5, finder.findInteger(arr4));

    // Test case 5: array with only one element missing (2)
    int[] arr5 = {0,1};
    assertEquals(2, finder.findInteger(arr5));
}
}
