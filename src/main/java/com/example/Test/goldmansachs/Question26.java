package com.example.Test.goldmansachs;

public class Question26 {
    public int findthelast(int n,int k){

        int winner = 0;

        for(int i=1;i<=n;i++){
            winner = (winner+k)%i;
        }

        return winner+1;

    }

    public  int findWinner(int n,int k){
        if(n==0){
            return 0;
        }
        return ((findWinner(n-1,k)+k-1)%n) +1;

    }
}
