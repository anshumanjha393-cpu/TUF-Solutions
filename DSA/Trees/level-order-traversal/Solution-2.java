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
    public List<List<Integer>> levelOrder(TreeNode root) {
        //your code goes here
        List<List<Integer>> ans=new ArrayList<>();
        Deque<TreeNode> dq=new ArrayDeque<>();
        if(root==null)  return ans;
        dq.offerLast(root);
        while(!dq.isEmpty()){
            int level=dq.size();
            List<Integer> temp=new ArrayList<>();
            for(int i=0;i<level;i++){
                if(dq.peekFirst().left!=null)dq.offerLast(dq.peekFirst().left);
                if(dq.peekFirst().right!=null)dq.offerLast(dq.peekFirst().right);
                temp.add(dq.pollFirst().data);
                
            }
            ans.add(temp);
        }
        return ans;

    }
}