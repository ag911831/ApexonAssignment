package com.example.Test.goldmansachs;

public class Question24 {

    public String longestPlaindrome(String s){
        if(s ==null||s.length()==0){
            return "";
        }
        if(s.length()==1){
            return s;
        }
        String ans = ""+s.charAt(0);


        for(int i=0;i<s.length();i++){
            int left = i;
            int right = i;
            while(left>=0&&right<s.length()){
                if(s.charAt(left)==s.charAt(right)){
                    if(right-left>ans.length()){
                        ans = s.substring(left,right+1);
                    }
                }else {
                    break;
                }
                left--;
                right++;
            }
             left = i-1;
             right = i;
            while(left>=0&&right<s.length()){
                if(s.charAt(left)==s.charAt(right)){
                    if(right-left>ans.length()){
                        ans = s.substring(left,right+1);
                    }

                }else{break;}
                left--;
                right++;
            }
        }

        return ans ;
    }




}
