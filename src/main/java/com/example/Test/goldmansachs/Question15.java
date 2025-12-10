package com.example.Test.goldmansachs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Question15 {

    // we are given a 2-d string array on contains name and another containg number;
public Double maximumAverageMarks(String[][] nums){
   if(nums.length==0){
       throw new RuntimeException();
   }
   Double ans =  Double.NEGATIVE_INFINITY;
   Map<String,List<Integer>> map = new HashMap<>();
   for(int i=0;i<nums.length;i++){
       try {
           Integer mark = Integer.parseInt(nums[i][1]);
           map.computeIfAbsent(nums[i][0],k->new ArrayList<>()).add(mark);
       }catch (IllegalArgumentException e){
           throw new NumberFormatException();
       }
   }

   for(Map.Entry<String,List<Integer>> map1 : map.entrySet()){
       List<Integer> list = map1.getValue();
       int sum =0;
       if(list.size()!=0){
           for(Integer integer : list){
               sum+=integer;
           }
           ans = Math.max(ans, (double) sum /list.size());
       }

   }

   return ans;

}
}
