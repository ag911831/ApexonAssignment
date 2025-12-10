package com.example.Test.goldmansachs;

public class Question20 {

    public String maxLength(String s){

        int left = 0;
        String ans = "";
        String curr = ""+s.charAt(0);

        for(int i =1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1)){
                curr+=s.charAt(i);

            }else{
                if(curr.length()>ans.length()){
                    ans = curr;
                }
                curr = ""+s.charAt(i);

            }
        }

        if(curr.length()>ans.length()){
            ans = curr;
        }


return ans;
    }
}
