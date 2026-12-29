class Solution {
    public int largestRectangleArea(int[] nums) {
        int[] nse=findnse(nums);
        int[] pse=findpse(nums);
        int maxarea=0;
        for(int i=0;i<nums.length;i++){
            maxarea=Math.max(maxarea,nums[i]*(nse[i]-pse[i]-1));
        }
        return maxarea;
       
    }
    private int[] findnse(int[] nums){
        int n=nums.length;
        Stack<Integer> s1=new Stack<>();
        int[] ans=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!s1.isEmpty()&&nums[i]<=nums[s1.peek()]){
                s1.pop();
            }
            if(s1.isEmpty()){
                ans[i]=n;
            }else{
                ans[i]=s1.peek();
            }
            s1.push(i);
        }
        return ans;
    }
    private int[] findpse(int[] nums){
        int n=nums.length;
        Stack<Integer> s2=new Stack<>();
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            while(!s2.isEmpty()&&nums[i] <nums[s2.peek()]){
                s2.pop();
            }
            if(s2.isEmpty()){
                ans[i]=-1;

            }else{
                ans[i]=s2.peek();
            }
            s2.push(i);
        }
        return ans;

    }
}
