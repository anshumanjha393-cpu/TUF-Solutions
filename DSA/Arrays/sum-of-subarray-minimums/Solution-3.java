class Solution {
    public int sumSubarrayMins(int[] nums) {
        int n=nums.length;
        int mod=(int)1e9+7;
        int[] nse=findnse(nums);
        int[] pse=findpse(nums);
        long total=0;// bug: was int, overflows on large inputs
        for(int i=0;i<n;i++){
            long left=i-pse[i];// bug: was int, overflows when multiplied
            long right=nse[i]-i;// bug: was int, overflows when multiplied
            total=(total+(right*left%mod)*nums[i]%mod)%mod;// bug: missing outer %mod and intermediate %mod
        }
        return (int)total;
    }
    private int[] findnse(int[] nums){
        Stack<Integer> s=new Stack<>();
        int n=nums.length;
        int[] ans=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty()&&nums[i]<=nums[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                ans[i]=n;// bug: was n-1, made right count off by 1
            }else{
                ans[i]=s.peek();
            }
            s.push(i);
        }
        return ans;
    }
    private int[] findpse(int[] nums){
        int n=nums.length;
        Stack<Integer> s2=new Stack<>();
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            while(!s2.isEmpty()&&nums[s2.peek()]>nums[i]){// bug: was nums[i]>=nums[s2.peek()] (reversed condition + non-strict duplicate handling)
                s2.pop();
            }
            if(s2.isEmpty()){
                res[i]=-1;
            }else{
                res[i]=s2.peek();
            }
            s2.push(i);
        }
        return res;
    }
}