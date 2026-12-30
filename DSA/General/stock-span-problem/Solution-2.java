class Solution {
    public int[] stockSpan(int[] nums, int n) {
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            int span=1;
            for(int j=i-1;j>=0;j--){
                if(nums[j]<=nums[i]){
                    span++;
                }else{
                    break;
                }
            }
            ans[i]=span;
        }
     return ans;
    }
}

