class Solution {
    public int[] nextSmallerElements(int[] nums) {
        // Your code goes here
        int n=nums.length;
        int[] ans=new int[n];
        Arrays.fill(ans,-1);
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[j]<nums[i]){
                    ans[i]=nums[j];
                    break;
                }
            }
        }
        return ans;
    }
}