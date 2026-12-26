class Solution {
    public int[] nextSmallerElements(int[] nums) {
        // Your code goes here
        int n=nums.length;
        Stack<Integer> s=new Stack<>();

        int[] ans=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty()&&nums[i]<=s.peek()){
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