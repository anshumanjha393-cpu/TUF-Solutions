class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        //your code goes here
        Arrays.sort(nums);
        Set<List<Integer>> ans=new HashSet<>();
        List<Integer> temp=new ArrayList<>();
        rec(nums,0,temp,ans);
        return new ArrayList<>(ans);

    }
    private void rec(int[] nums,int idx,List<Integer> temp,Set<List<Integer>> ans){
        if(idx==nums.length){
            ans.add(new ArrayList<>(temp));
            return ;
        }
        temp.add(nums[idx]);
        rec(nums,idx+1,temp,ans);
        temp.remove(temp.size()-1);
        // while(idx+1<nums.length&&nums[idx]==nums[idx+1]){
        //     idx++;
        // }
        rec(nums,idx+1,temp,ans);
    }

}