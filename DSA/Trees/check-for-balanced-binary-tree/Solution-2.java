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
        if(root==null) return true;
        int leftheight=findheight(root.left);
        int rightheight=findheight(root.right);
        if(Math.abs(leftheight-rightheight)>1) return false;
        boolean left=isBalanced(root.left);
        boolean right= isBalanced(root.right);
        if(!left||!right) return false;
        return true;
        
	}
    private int findheight(TreeNode node){
        if(node==null) return 0;
        int left=findheight(node.left);
        int right=findheight(node.right);
        return 1+Math.max(left,right);
    }
}