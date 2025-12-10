package com.example.Test.goldmansachs;

import org.apache.logging.log4j.util.Strings;

import java.util.*;

public class Question7 {
    public final TrieNode root ;

    public Question7(){
        root = new TrieNode();
    }

    public void insert(String s){
        TrieNode node = root;
        for(int i=0;i<s.length();i++){
            int index = s.charAt(i)-'a';
            if(node.chidren[index]==null){
                node.chidren[index]  = new TrieNode();
            }
            node = node.chidren[index];
        }
        node.isEnd=true;
    }
    public boolean search(String s){
        TrieNode node = root;
        for(int i=0;i<s.length();i++){
            int index = s.charAt(i)-'a';
            if(node.chidren[index]==null){
                return false;
            }
            node = node.chidren[index];
        }
       return node.isEnd;
    }
    public boolean prefix(String s){
        TrieNode node = root;
        for(int i=0;i<s.length();i++){
            int index = s.charAt(i)-'a';
            if(node.chidren[index]==null){
                return false;
            }
            node = node.chidren[index];
        }
        return true;
    }
}

class TrieNode{
    TrieNode[] chidren = new TrieNode[26];
    boolean isEnd;
}

