class Solution {
    public int rowWithMax1s(int[][] mat) {
        int ans=-1;
        int count=0;
        for(int i=0;i<mat.length;i++){
            int rowcount=0;
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==1) rowcount++;
            }
            if(rowcount>count){
                count=rowcount;
                ans=i;
            }
        }
       return ans;
    }
}