class Solution {
    public int rowWithMax1s(int[][] mat) {
        int ans=-1;
        int count=0;
        for(int i=0;i<mat.length;i++){
            
            int left=0;
            int right=mat[0].length-1;
            while(left<=right){
                int mid=(left+right)/2;
                if(mat[i][mid]==1){
                    right=mid-1;
                }
                else{
                    left=mid+1;
                }
            }
            int rowcount=mat[0].length-left;
            if(rowcount>count){
                count=rowcount;
                ans=i;
            }
            
        }
        return ans;
       
    }
}