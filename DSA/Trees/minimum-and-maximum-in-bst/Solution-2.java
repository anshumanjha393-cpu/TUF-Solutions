/**
 * Definition for a binary tree node.
 * class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 * }
 */

class Solution {
    public int[] findMinMax(TreeNode root) {
        // Your code goes here
        if(root==null) return new int[]{};
        return new int[]{findmin(root),findmax(root)};
    }
    private int findmin(TreeNode root){
        if(root.left==null) return root.val;
    return findmin(root.left);
    }
    private int findmax(TreeNode root){
        if(root.right==null) return root.val;
        return findmax(root.right);
    }
    
}