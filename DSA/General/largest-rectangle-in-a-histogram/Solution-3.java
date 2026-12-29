class Solution {
    public int largestRectangleArea(int[] nums) {
        int n=nums.length;
        Stack<Integer> s=new Stack<>();
        int maxarea=0;
        for(int i=0;i<n;i++){
            while(!s.isEmpty()&&nums[s.peek()]>nums[i]){
                int element=s.pop();
                int nse=i;
                int pse=(s.isEmpty())?-1:s.peek();
                maxarea=Math.max(maxarea,nums[element]*(nse-pse-1));

            }
            s.push(i);
        }
        while(!s.isEmpty()){
            int element=s.pop();
            int nse=n;
             int pse=(s.isEmpty())?-1:s.peek();
               maxarea=Math.max(maxarea,nums[element]*(nse-pse-1));

        }
       return maxarea;
    }
}
