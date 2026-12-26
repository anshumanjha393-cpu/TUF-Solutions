class Solution {
    public int[] nextLargerElement(int[] nums) {
        int[] ans=new int[nums.length];
        Arrays.fill(ans,-1);
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[j]>nums[i]){
                    ans[i]=nums[j];
                    break;
                }
            }
        }
        return ans;
    
    }
}