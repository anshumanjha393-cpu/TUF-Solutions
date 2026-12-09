class Solution {
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        //your code goes here
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        rec(nums,target,0,temp,ans);
        return ans;

    }
    private void rec(int[] nums,int target,int idx,List<Integer> temp,List<List<Integer>> ans){
        if(idx==nums.length){
            if(target==0){
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        //pick
        if(nums[idx]<=target){
            target-=nums[idx];
        temp.add(nums[idx]);
        rec(nums,target,idx+1,temp,ans);
        target+=nums[idx];
        temp.remove(temp.size()-1);
        }
        //notpick
        while(idx+1<nums.length&&nums[idx]==nums[idx+1]){
            idx++;
        }
        rec(nums,target,idx+1,temp,ans);
    }
}