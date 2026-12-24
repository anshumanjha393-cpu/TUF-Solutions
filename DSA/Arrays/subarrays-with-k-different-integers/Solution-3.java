class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        // Your code goes here
        return helper(nums,k)-helper(nums,k-1);
        
    }
    private int helper(int[] nums,int k){
        if(k<0) return 0;
        int l=0;
        int r=0;
        int count=0;
        Map<Integer,Integer> map=new HashMap<>();
        while(r<nums.length){
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);
            while(map.size()>k){
                int key =nums[l];
                map.put(key,map.get(key)-1);
                if(map.get(key)==0){
                    map.remove(key);
                }
                l++;
            }
            count=count+(r-l)+1;
            r++;

        }
        return count;
    }
}