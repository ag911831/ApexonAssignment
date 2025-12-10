package com.example.Test.goldmansachs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Question17 {

    // we have given a Dictonary And a Word that be anagram of the given word .

    public String[] findFormedWordsFromGivenWords(String[] strings, String s){
//        char[] target = s.toCharArray();
//        Arrays.sort(target);
//        String key = new String(target);
//        List<String> list = new ArrayList<>();
//        for(int i=0;i<strings.length;i++){
//            String curr = strings[i];
//            char[] newArray = curr.toCharArray();
//            Arrays.sort(newArray);
//            String value =  new String(newArray);
//            System.out.println(key+" "+value);
//            if(key.equals(value)){
//                System.out.println(curr);
//                list.add(curr);
//            }
//        }
//return list.toArray(new String[0]);

        int[] arr = new int[26];
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }
        List<String> list = new ArrayList<>();
        for(int i=0;i<strings.length;i++){
            String word = strings[i];
            int[] drr = new int[26];
            for(int j=0;j<word.length();j++){
                drr[word.charAt(j)-'a']++;
            }

            if(Arrays.equals(arr,drr)){
                list.add(word);
            }

        }

        return list.toArray(new String[0]);

    }


}
