package com.example.Test.goldmansachs;

public class Question3 {
    public TreeNode createDummyData(){
        TreeNode head = new TreeNode(1);
        head.left = new TreeNode(2);
        head.right = new TreeNode(3);
        head.left.left = new TreeNode(4);
        head.left.right = new TreeNode(5);

        return head;
    }

  public void inOrder(TreeNode node){
      if(node==null){
          return;
      }
      inOrder(node.left);
      System.out.println(node.data);
      inOrder(node.right);
  }



}

