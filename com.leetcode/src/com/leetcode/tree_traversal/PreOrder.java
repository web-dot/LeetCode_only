package com.leetcode.tree_traversal;

import java.util.ArrayList;
import java.util.List;

public class PreOrder {
	
	// leetcode 144
	public static List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        preorder(root, list);
        return list;
    }

    private static void preorder(TreeNode root, List<Integer> list){
         if(root == null)return;
        list.add(root.val);
        preorder(root.left, list);
        preorder(root.right, list);
    }

	public static void main(String[] args) {
		TreeNode root = new TreeNode(1);
		root.left = new TreeNode(2);
		root.right = new TreeNode(3);
		
		root.left.left = new TreeNode(4);
		root.left.right = new TreeNode(5);
		root.left.right.left = new TreeNode(6);
		root.left.right.right = new TreeNode(7);
		
		root.right.right = new TreeNode(8);
		root.right.right.left = new TreeNode(9);
		
		
		List<Integer> list = preorderTraversal(root);
		System.out.println(list);
	}
}
