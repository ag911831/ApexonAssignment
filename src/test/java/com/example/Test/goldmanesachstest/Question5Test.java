package com.example.Test.goldmanesachstest;

import com.example.Test.goldmansachs.Question5;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Question5Test {
    
    Question5 finder = new Question5();

    @Test
    public void testOddTotalLength() {
        int[] nums1 = {1, 3};
        int[] nums2 = {2};
        assertEquals(2.0, finder.medianOfTwoArray(nums1, nums2));
    }

    @Test
    public void testEvenTotalLength() {
        int[] nums1 = {1, 2};
        int[] nums2 = {3, 4};
        assertEquals(2.5, finder.medianOfTwoArray(nums1, nums2));
    }

    @Test
    public void testEmptyAndNonEmpty() {
        int[] nums1 = {};
        int[] nums2 = {1};
        assertEquals(1.0, finder.medianOfTwoArray(nums1, nums2));
    }

    @Test
    public void testBothEmptyArrays() {
        int[] nums1 = {};
        int[] nums2 = {};
        assertEquals(-1, finder.medianOfTwoArray(nums1, nums2));
    }

    @Test
    public void testArraysWithDuplicates() {
        int[] nums1 = {1, 2, 2};
        int[] nums2 = {2, 3, 4};
        assertEquals(2.0, finder.medianOfTwoArray(nums1, nums2));
    }

    @Test
    public void testDifferentSizes() {
        int[] nums1 = {1, 3, 8, 9, 15};
        int[] nums2 = {7, 11, 18, 19, 21, 25};
        assertEquals(11.0, finder.medianOfTwoArray(nums1, nums2));
    }

    @Test
    public void testNegativeNumbers() {
        int[] nums1 = {-5, -3, -1};
        int[] nums2 = {-2, 0, 2};
        assertEquals(-1.5, finder.medianOfTwoArray(nums1, nums2));
    }
}
