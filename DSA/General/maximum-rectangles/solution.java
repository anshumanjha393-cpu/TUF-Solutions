class Solution {
    public int maximalAreaOfSubMatrixOfAll1(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int maxans=0;
        int[][] psum=new int[m][n];
        for(int j=0;j<n;j++){
            int sum=0;
            for(int i=0;i<m;i++){
                sum+=matrix[i][j];
                if(matrix[i][j]==0)sum=0;
                psum[i][j]=sum;
            }
        }
        for(int i=0;i<m;i++){
            maxans=Math.max(maxans,largesthistogram(psum[i]));
        }
        return maxans;

       
    }
    private int largesthistogram(int[] nums){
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
