class Solution {
    public boolean checkSubsequenceSum(int[] nums, int k) {
         //your code goes here
         return rec(nums,k,0,0);
    }
    private boolean rec(int[] nums,int k,int idx,int sum){
         if(sum==k) return true;
        if(idx==nums.length) return false;
    
        sum+=nums[idx];
      
       if( rec(nums,k,idx+1,sum)) return true;
        sum-=nums[idx];
       
        if(rec(nums,k,idx+1,sum)) return true;
        return false;

    }
}