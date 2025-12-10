package com.example.Test.goldmansachs;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Question16 {
    // we are given a string array we have to find that which has frequesnt Ip Address ;


    public String findMaxIpAdress(String[] str){

        if(str == null || str.length==0){
            return "";
        }

        Map<String,Integer> map = new LinkedHashMap<>();




        for(String s : str){
            if(s ==null||s.isEmpty()){
                continue;
            }
            String[] list = s.split("\\s+");

            if(list.length==0){
                continue;
            }

            String key = list[0];
            if(isValidIp(key)){
            map.put(key,map.getOrDefault(key,0)+1);}
        }
        int maxFreq = 0;
        String ans = "";
        for(Map.Entry<String,Integer> entry : map.entrySet()){
            if(entry.getValue()>maxFreq){
                maxFreq =entry.getValue();
                ans = entry.getKey();
            }
        }

        return ans;

    }

    public boolean isValidIp(String str){
        if(str==null||str.isEmpty()){
            return false;
        }
        String[] arr = str.split("\\.");
        if(arr.length!=4){
            return false;
        }

        for(int i =0;i< arr.length;i++){
            try {


            int ele = Integer.parseInt(arr[i]);
            if(ele>255||ele<0){
                return false;
            }}
            catch (NumberFormatException e){
                return false;

            }
        }

        return true;


    }
}
