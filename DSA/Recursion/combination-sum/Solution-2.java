class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        rec(nums, target, 0, temp, ans);
        return ans;
    }

    public void rec(int[] nums, int target, int idx, List<Integer> temp, List<List<Integer>> ans) {
        if (idx == nums.length) {
            if (target == 0) {
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        //pick
        if (nums[idx] <= target) {
            target -= nums[idx];
            temp.add(nums[idx]);
            rec(nums, target, idx, temp, ans);
            target += nums[idx];
            temp.remove(temp.size() - 1);
        }
        //not pick
        rec(nums, target, idx + 1, temp, ans);
    }
}