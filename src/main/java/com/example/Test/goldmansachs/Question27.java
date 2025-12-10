package com.example.Test.goldmansachs;

import java.util.HashSet;

public class Question27 {
    public int findCycle(int[] nums){
        if(nums.length<2){
            return -1;
        }
        HashSet<Integer> set = new HashSet<>();
        int n = nums.length;

        int i=0;

        while (true){
            if(nums[i]==0||(i+Math.abs(nums[i]))%n ==i){
                return -1;
            }
            i = (i+Math.abs(nums[i]))%n;

            if(i<0||i>=n){
                return -1;
            }
            if(set.contains(i)){
                return set.size();
            }
            set.add(i);
        }

    }
}
