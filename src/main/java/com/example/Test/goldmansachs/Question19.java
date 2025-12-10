package com.example.Test.goldmansachs;

import java.util.HashMap;
import java.util.Map;

public class Question19 {

    public String fraction(int n , int d){

     if(n==0||d==1){
         return Integer.toString(n);
     }
     if(d==0){
         return "undefined";
     }
     Long num = Math.abs((long) n);
     Long dem = Math.abs((long) d);
     StringBuilder stringBuilder = new StringBuilder();
     if(n<0^d<0){
         stringBuilder.append("-");
     }
     Long remainder = num%dem;
        stringBuilder.append(num/dem);
     if(remainder==0){
         return stringBuilder.toString();
     }
     stringBuilder.append(".");
     Map<Long,Integer> map = new HashMap<>();
     while(remainder!=0){
         if(map.containsKey(remainder)){
             int start = map.get(remainder);
             stringBuilder.insert(start,"(");
             stringBuilder.append(")");
             break;
         }
         map.put(remainder,stringBuilder.length());
         remainder*=10;
         stringBuilder.append(remainder/dem);
         remainder = remainder%dem;


     }
return  stringBuilder.toString();
    }
}
