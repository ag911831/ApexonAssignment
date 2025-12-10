package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question13;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question13Test {

Question13 obj = new Question13();
    @Test
    public void testExample1() {
        int[] arr = {2, 4, 6, 10, 2, 1};
        int K = 12;
        // Sub-arrays summing to 12: [6,6] or [10,2], shortest length is 2
        assertEquals(2, obj.minSubArrayHasToatlSumK(arr, K));
    }

    @Test
    public void testExample2() {
        int[] arr = {5, 8, 50, 4};
        int K = 50;
        // Single element 50 matches sum
        assertEquals(1, obj.minSubArrayHasToatlSumK(arr, K));
    }

    @Test
    public void testNoSubarray() {
        int[] arr = {1, 2, 3, 4, 5};
        int K = 20;
        // No subarray sums to 20
        assertEquals(-1, obj.minSubArrayHasToatlSumK(arr, K));
    }

    @Test
    public void testEntireArray() {
        int[] arr = {1, 2, 3, 4, 5};
        int K = 15;
        // Sum of entire array is 15, shortest subarray length is 5
        assertEquals(5, obj.minSubArrayHasToatlSumK(arr, K));
    }

    @Test
    public void testMultipleSubarrays() {
        int[] arr = {1, 2, 2, 3, 4};
        int K = 5;
        // Subarrays: [2,3], [1,2,2], shortest length is 2
        assertEquals(2, obj.minSubArrayHasToatlSumK(arr, K));
    }

    @Test
    public void testSingleElementMatch() {
        int[] arr = {5, 3, 7, 1};
        int K = 7;
        // Single element 7 matches sum
        assertEquals(1, obj.minSubArrayHasToatlSumK(arr, K));
    }

    @Test
    public void testNegativeNumbers() {
        int[] arr = {2, -1, 2, 3, -2};
        int K = 4;
        // Subarray [2, -1, 2, 3, -2] sums to 4, but [2, 3, -2] sums to 3, no shorter exact sum 4
        // Actually subarray [2, -1, 2, 3, -2] sums to 4 (length 5)
        assertEquals(3, obj.minSubArrayHasToatlSumK(arr, K));
    }
}
