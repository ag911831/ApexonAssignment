package com.example.Test.goldmansachs;

public class Question5 {
    public Double medianOfTwoArray(int[] arr1, int[] arr2) {
        int m  = arr1.length;
        int n = arr2.length;
        if(m==0&&n==0){
            return -1.0;
        }
        if(m>n){
            return medianOfTwoArray(arr2,arr1);
        }
        int left = 0;
        int right = m;
        int mid = (m+n+1)/2;
        while (left<=right){
            int mid1 = (left + right)/2;
            int mid2 = mid-mid1;
            int l1 = mid1 ==0?Integer.MIN_VALUE : arr1[mid1-1];
            int r1 = mid1==m ?Integer.MAX_VALUE : arr1[mid1];
            int l2 =  mid2==0 ? Integer.MIN_VALUE : arr2[mid2-1];
            int r2 = mid2==n ? Integer.MAX_VALUE : arr2[mid2];
            if(l1<=r2&&l2<=r1){
                if((m+n)%2==0){
                    return (Math.max(l1,l2) + Math.min(r1,r2))/2.0;
                }else {
                    return Math.max(l1,l2)/1.0;
                }
            }

            if(l1>r2){
                right = mid1-1;
            }else{
                left = mid1+1;
            }
        }

      return -1.0;
    }
}
