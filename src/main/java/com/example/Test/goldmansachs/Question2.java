package com.example.Test.goldmansachs;

public class Question2 {
    public String solution(String[] strings, String substring) {
       String ans = "";
       for(String s : strings){
           if(s.indexOf(substring)>=0&&s.length()>ans.length()){

               ans= s;

           }
       }

       return ans;
    }
}
