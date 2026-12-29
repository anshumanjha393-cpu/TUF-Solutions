class Solution {
    public int[] asteroidCollision(int[] nums) {
        Stack<Integer> s=new Stack<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]>0){
                s.push(nums[i]);
            }else{
                while(!s.isEmpty()&&s.peek()>0&&s.peek()<Math.abs(nums[i])){
                    s.pop();
                }
                if(!s.isEmpty()&&s.peek()==-nums[i]){
                    s.pop();
                }else if(s.isEmpty()||s.peek()<0){
                    s.push(nums[i]);
                }

            }
        }
        int[] ans=new int[s.size()];
        for(int i=ans.length-1;i>=0;i--){
            ans[i]=s.pop();
        }
        return ans;
    
    }
}