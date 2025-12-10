package com.example.Test.goldmansachs;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Question8 {
    public Character nonReapeatinCharactor(String s) {

        int[] arr = new int[128];
        for (char c : s.toCharArray()) {
            int index = c ;
            arr[index]++;
        }

        for (char c : s.toCharArray()) {
            int index = c;
            if (arr[index] == 1) {
                return c;
            }
        }

        return null;


//return s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(e-> e.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(null);

//  return s.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(e -> e.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(null);
//    }

    }

}
