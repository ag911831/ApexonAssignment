package com.example.Test.goldmansachs;

public class Question13 {

    // we have to find a  min subarry length that have values equal to k

    public int minSubArrayHasToatlSumK(int[] nums, int k) {
        int ans = Integer.MAX_VALUE;
        int sum = 0;
        int left = 0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            while(sum>k){
                sum-=nums[left++];
            }
            if(sum == k){
                ans = Math.min(ans,i-left+1);
            }

        }
        return ans==Integer.MAX_VALUE ? -1 : ans;

    }


}
