class Solution {
    public List<Integer> count_NGE(int[] nums, int[] indices) {
        // Your code goes here
        int n=nums.length;
        List<Integer> ans=new ArrayList<>();
        
            for(int idx:indices){
            int count=0;
                for(int j=idx+1;j<n;j++){
                    if(nums[j]>nums[idx]){
                        count++;
                    }

                }
                    ans.add(count);
            
        }
        return ans;
    }
}