class Solution {
    public List<Integer> subsetSums(int[] nums) {
        //your code goes here
        List<Integer> ans=new ArrayList<>();
        rec(nums,0,0,ans);
        return ans;

    }
    private void rec(int[] nums,int idx,int sum,List<Integer> ans){
        if(idx==nums.length){
            ans.add(sum);
            return;
        }
        sum+=nums[idx];
        rec(nums,idx+1,sum,ans);
        sum-=nums[idx];
        rec(nums,idx+1,sum,ans);
    }
}