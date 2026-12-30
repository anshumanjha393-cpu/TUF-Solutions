class Solution {
    public int[] stockSpan(int[] nums, int n) {
        int[] pge=findpge(nums,n);
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            res[i]=i-pge[i];

        }
        return res;
     
    }
    private int[] findpge(int[] nums,int n){
        Stack<Integer> s=new Stack<>();
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            while(!s.isEmpty()&&nums[i]>=nums[s.peek()]){
                s.pop();
            }
            ans[i]=(s.isEmpty())?-1:s.peek();
            s.push(i);
        }
        return ans;
        

    }
}

