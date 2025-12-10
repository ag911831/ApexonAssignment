package com.example.Test.goldmansachs;

public class Question14 {
    public Boolean isPowerOfTen(int k) {
if(k<=0){
    return false;
}
while (k>9){
    int remainder = k%10;
    if(remainder!=0){
        return false;
    }
    k/= 10;
}

return k==1?true:false;

    }
}
