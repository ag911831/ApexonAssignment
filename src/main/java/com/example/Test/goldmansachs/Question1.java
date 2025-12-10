package com.example.Test.goldmansachs;

public class Question1 {
    public String Solution(String s) {
       StringBuilder ans = new StringBuilder();
       int count =1;
       if(s.length()==0){
           return ans.toString();
       }
       for(int i=1;i<s.length();i++){
           if(s.charAt(i-1)!=s.charAt(i)){
               ans.append(s.charAt(i-1));
               ans.append(count);
               count=1;
           }else{
               count++;
           }
       }

       ans.append(s.charAt(s.length()-1)).append(count);

return ans.toString();
    }
}
