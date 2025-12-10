package com.example.Test.goldmansachs;

public class Question11 {
    public int minimumNumberInRotatedArray(int[] arr){
        if(arr.length==0){
            return -1;
        }
      int left = 0;
      int right = arr.length -1;
      while(left<right){
          int mid = (left+right)/2;
          if(arr[mid]>arr[right]){
              left = mid+1;
          }else{
              right = mid;
          }
      }

      return arr[left];

    }
}
