package com.example.Test.goldmansachs;

public class Question22 {

int[] dp ;
    public int totalPath(int n) {
        dp = new int[n + 1];
//        return helper(n);
        return helper1(n);
    }

    private int helper1(int n) {
            int x1 = 1;
            int x0 = 1;
            for(int i=2;i<=n;i++){
                int x3 = x1+x0;
                x0 = x1;
                x1=x3;
            }

            return x1;
    }

    private int helper(int n) {
            if(n==0||n==1){
                return 1;
            }
            if(dp[n]!=0){
                return dp[n];
            }

            dp[n] = helper(n-1)+helper(n-2);

            return dp[n];
        }


    }
