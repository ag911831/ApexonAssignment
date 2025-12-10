package com.example.Test.goldmansachs;

public class Question21 {
    public String addNumber(int a, int b, int c, int d) {

        int x = a*d + c*b;
        int y = b*d;
        if(y==0){
            return "Error: Denominator cannot be zero.";
        }
        if(x==y){
            return "1/1";
        }
        int gcd = findGcd(x,y);
        x /= gcd;
        y /=gcd;

        String ans = x+"/"+y;

        return ans;

    }

    private int findGcd(int x, int y) {
        if(y==0){
            return x;
        }
        return findGcd(y,x%y);
    }
}
