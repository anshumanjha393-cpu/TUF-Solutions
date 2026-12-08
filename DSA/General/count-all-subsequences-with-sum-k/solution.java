class Solution {
    public int countSubsequenceWithTargetSum(int[] nums, int k) {
        //your code goes here
        return rec(nums,k,0,0);
    }
    private int rec(int[] nums,int k,int idx,int sum ){
       if(idx==nums.length){
        return (sum==k)? 1:0;
       }
        sum+=nums[idx];
        int take=rec(nums,k,idx+1,sum);
        sum-=nums[idx];
       int nottake= rec(nums,k,idx+1,sum);
        return take+nottake;
    }
}