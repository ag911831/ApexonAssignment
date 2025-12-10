package com.example.Test.utils;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeTest {
    int data;
    BinaryTreeTest left;
    BinaryTreeTest right;

    public BinaryTreeTest(int data) {
        this.right = null;
        this.left = null;
        this.data = data;
    }
     public void addNode(BinaryTreeTest newNode){
        if(left==null){
            left = newNode;
        } else if (right==null) {
            right =newNode;
        }else {
            left.addNode(newNode);
        }
     }
     public void preorder(){
         System.out.println(data);
        if(left!=null){
            left.preorder();
        }

         if(right!=null){
             right.preorder();
         }
     }

    public void inorder(){

        if(left!=null){
            left.preorder();
        }
        System.out.println(data);
        if(right!=null){
            right.preorder();
        }
    }

    public void LevelOrder(){
        Queue<BinaryTreeTest> list = new LinkedList<>();
        list.add(this);
        while (!list.isEmpty()){
            BinaryTreeTest currentNode = list.poll();
            System.out.println(currentNode.data);

            if(currentNode.left!=null){
                list.add(currentNode.left);
            }
            if(currentNode.right!= null){
                list.add(currentNode.right);
            }
        }
    }


}
