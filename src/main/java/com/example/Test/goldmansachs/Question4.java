package com.example.Test.goldmansachs;

public class Question4 {
    public int[] solution(String strings){
       int[] ans = new int[2];
       for (int i=0;i<strings.length();i++){
           switch (strings.charAt(i)){
               case 'U' : ans[1]++;break;
               case 'D' : ans[1]--;break;
               case 'L' : ans[0]--;break;
               case 'R' : ans[0]++;break;
           }
       }

       return ans;

    }

    public String converter(String strings) {
        // for converting into String conating only letter UDLR;
        String ans = "";
        int count =1;
        String digit = "";

        for(int i=0;i<strings.length();i++){
            if(Character.isDigit(strings.charAt(i))){
                digit+=strings.charAt(i);
            }else if(digit!="") {
                count = Integer.parseInt(digit);
                digit = "";
            }
            switch (strings.charAt(i)){
                case 'U' : {
                    while (count>0){
                        ans+='U';
                        count--;
                    }
                    count =1;
                    break;
                }
                case 'D' : {
                    while (count>0){
                    ans+='D';
                    count--;
                }
                    count =1;
                    break;
                }
                case 'L' : {
                    while (count>0){
                        ans+='L';
                        count--;
                    }
                    count =1;
                    break;
                }
                case 'R' : {
                    while (count>0){
                        ans+='R';
                        count--;
                    }
                    count =1;
                    break;
                }

            }
        }
        return ans ;

    }

}
