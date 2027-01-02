/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int data;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int val) { data = val; left = null, right = null }
 * }
 **/

class Solution {
    public boolean isBalanced(TreeNode root) {
        //your code goes here
        return (height(root)!=-1);
	}
    private int height(TreeNode node){
        if(node ==null) return 0;
        int left=height(node.left);
        int right=height(node.right);
        if(Math.abs(left-right)>1) return -1;
        if(left==-1|| right==-1) return -1;
        return 1+Math.max(left,right);
    }
}