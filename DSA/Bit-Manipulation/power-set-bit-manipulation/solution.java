class Solution {
    public List<List<Integer>> powerSet(int[] nums) {
        //your code goes here
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        rec(nums,0,temp,ans);
        return ans;
    }
    private void rec(int[] nums,int idx,List<Integer> temp,List<List<Integer>> ans){
        if(idx==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[idx]);
        rec(nums,idx+1,temp,ans);
        temp.remove(temp.size()-1);
        rec(nums,idx+1,temp,ans);
    }
}