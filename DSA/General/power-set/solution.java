class Solution {
    public List<List<Integer>> powerSet(int[] nums) {
        //your code goes here
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> res=new ArrayList<>();
        rec(0,nums,ans,res);
        return ans;

    }
    private void rec(int idx,int[] nums,List<List<Integer>> ans,List<Integer> res){
        if(idx==nums.length){
            ans.add(new ArrayList<>(res));
            return ;
        }
        res.add(nums[idx]);
        rec(idx+1,nums,ans,res);
        res.remove(res.size()-1);
        rec(idx+1,nums,ans,res);

    }
}