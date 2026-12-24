class Solution {
    public int numberOfOddSubarrays(int[] nums, int k) {
        //your code goes here
        return helper(nums,k)-helper(nums,k-1);
    }
    private int helper(int[] nums,int k){
        if(k<0) return 0;
        int l=0;
        int r=0;
        int count=0;
        int sum=0;
        while(r<nums.length){
            sum=sum+(nums[r]%2);
            while(sum>k){
                sum=sum-(nums[l]%2);
                l++;
            }
            count=count+(r-l)+1;
            r++;
        }
        return count;
    }
}