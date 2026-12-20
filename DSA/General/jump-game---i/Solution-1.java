class Solution {
    public boolean canJump(int[] nums) {
        //your code goes here
        int n=nums.length-1;
        int maxidx=0;
        
        
        for(int i=0;i<nums.length;i++){
            if(i>maxidx) return false;
            maxidx=Math.max(maxidx,i+nums[i]);
            if(maxidx>=n) return true;
        }
        return false;
    }
}