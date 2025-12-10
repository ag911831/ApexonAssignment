package com.example.Test.goldmansachs;

public class Question12 {

    public String isReachingisPossiable(int[] arr1, int[] arr2) {

        int r1 = arr1[0];
        int c1 = arr1[1];
        int r2 = arr2[0];
        int c2 = arr2[1];

        if ((r1 + c1) % 2 != (r2 + c2) % 2) {
            return "NO";
        }

        if (r1 == r2 && c1 == c2) {
            return "YES 0";
        }

        if (Math.abs(r2 - r1) == Math.abs(c2 - c1)) {
            return "YES 1";
        }

        return "YES 2";

    }

    public class Question14 {

        public Boolean isPowerOfTen(int k){

            while (k>1){
                if(k%10!=0){
                    return false;
                }
                k = k/10;
            }

            return true;

        }

    }
}
