package com.example.Test.goldmansachs;

public class Question18 {
    public int findInteger(int[] arr){

//        int sum = 0;
//        int n = arr.length;
//
//        for(int i=0;i<n;i++){
//            sum+=arr[i];
//        }
//        int totalSum = (n*(n+1))/2;
//
//        return totalSum - sum;

        int left = 0;
        int right = arr.length-1;
        while(left<=right){
            int mid = left + (right-left)/2;
            if(mid ==arr[mid]){
                left = mid+1;

            }else{
                right = mid-1;
            }
        }
return left;

    }
}
