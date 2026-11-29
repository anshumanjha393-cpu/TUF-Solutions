class Solution {
    public int largestElement(int[] nums) {
        int ans=nums[0];
        for(int num:nums){
            ans=Math.max(num,ans);
        }
        return ans;
    
    }
}