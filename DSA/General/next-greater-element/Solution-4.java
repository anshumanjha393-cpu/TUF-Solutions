class Solution {
    public int[] nextLargerElement(int[] nums) {
        int n=nums.length;
        int[] ans=new int[n];
        Stack<Integer> s=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty()&&nums[i]>=s.peek()){
                s.pop();
            }
            if(s.isEmpty()){
                ans[i]=-1;
            }else{
                ans[i]=s.peek();
            }
            s.push(nums[i]);
        }
        return ans;
    
    }
}