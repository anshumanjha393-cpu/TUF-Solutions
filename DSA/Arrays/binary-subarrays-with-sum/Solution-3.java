class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        //your code goes here
        int r1=helper(nums,goal);
        int r2=helper(nums,goal-1);
        return r1-r2;

    }
    //return no.of subarrarys whose sum<=k
    private int helper(int[] nums,int goal){
        if(goal<0) return 0;
        int count=0;
        int sum=0;
        int l=0;
        int r=0;
        while(r<nums.length){
            sum+=nums[r];
            while(sum>goal){
                sum-=nums[l];
                l++;
            }
            count=count+(r-l)+1;
            r++;
        }
        return count;

    }
}