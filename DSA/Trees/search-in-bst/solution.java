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
    public TreeNode searchBST(TreeNode root, int val) {
        //your code goes here
        return rec(root,val);

    }
    private TreeNode rec(TreeNode node,int val){
        if(node==null) return null;
        if(node.data==val) return node;
        if(node.data>val) return rec(node.left,val);
        return rec(node.right,val);
    
        
    }
}