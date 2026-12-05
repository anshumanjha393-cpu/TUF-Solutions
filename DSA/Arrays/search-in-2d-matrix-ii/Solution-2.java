class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
        for(int i=0;i<mat.length;i++){
            int left=0;
            int right=mat[0].length-1;
            while(left<=right){
                int mid=(left+right)/2;
                if(mat[i][mid]==target) return true;
                if(mat[i][mid]>target){
                    right=mid-1;
                }
                else{
                    left=mid+1;
                }
            }

        }
        return false;
      
    }
}