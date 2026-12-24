class Solution {
    public int numberOfOddSubarrays(int[] nums, int k) {
        //your code goes here
        int count=0;
        for(int i=0;i<nums.length;i++){
            int odd_n=0;
            for(int j=i;j<nums.length;j++){
                if(nums[j]%2==1){
                    odd_n++;
                }
                if(odd_n==k){
                    count+=1;
                    
                }else{
                    continue;
                }
            }
        }
        return count;
    }
}