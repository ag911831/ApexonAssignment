package com.example.Test.goldmansachs;

public class Question9 {
    public int finMinimumDistanceBetweenTwoWords(String s, String s1, String s2) {
        int minDis = Integer.MIN_VALUE;
        String[] arr = s.split("\\s+");
        String pre = "";
        int index = -1;

        for(int i=0;i<arr.length;i++){

            if(arr[i].equals(s1)||arr[i].equals(s2)){
                if(index!=-1&&!pre.equals(arr[i])){
                    minDis = Math.max(minDis,i-index-1);
                }
                    pre = arr[i];
                    index=i;

            }

        }
        return minDis==Integer.MIN_VALUE?-1 :minDis;

    }


}
