class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        int n=nums.length;
        int[] nge=findnge(nums);
        int[] pge=findpge(nums);
        int[] nse=findnse(nums);
        int[] pse=findpse(nums);

        for(int i=0;i<nums.length;i++){
            long leftmin=i-pse[i];
            long rightmin=nse[i]-i;
            long min=(leftmin*rightmin)*nums[i];
            long leftmax=i-pge[i];
            long rightmax=nge[i]-i;
            long max=(leftmax*rightmax)*nums[i];
            sum+=max-min;
            
            
            
            
                           }
     return sum;
    }
    private int[] findnge(int[] nums){
        Stack<Integer> s=new Stack<>();
        int n=nums.length;
        int[] ans=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty()&&nums[i]>=nums[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                ans[i]=n;
            }else{
                ans[i]=s.peek();
            }
            s.push(i);
        }
        return ans;
    }
    private int[] findpge(int[] nums){
        int n=nums.length;
        Stack<Integer> s2=new Stack<>();
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            while(!s2.isEmpty()&&nums[s2.peek()]<nums[i]){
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