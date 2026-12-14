class Solution {
    public List<List<String>> solveNQueens(int n) {
        //optimize code 
        List<List<String>> ans=new ArrayList<>();
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
    }
    int[] leftrow=new int[n];
    int[] lowerdiagonal=new int[2*n-1];
    int[] upperdiagonal=new int[2*n-1];
    solve(0,board,ans,leftrow,lowerdiagonal,upperdiagonal,n);
    return ans;
    }
    private void solve(int col,char[][] board,List<List<String>> ans,int[]leftrow,int[] lowerdiagonal,int[] upperdiagonal,int n){
        if(col==n){
            List<String> temp=new  ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }
        for(int row=0;row<n;row++){
            if(leftrow[row]==0&&lowerdiagonal[row+col]==0&&upperdiagonal[(n-1)+(col-row)]==0){
                leftrow[row]=1;
                lowerdiagonal[row+col]=1;
                upperdiagonal[(n-1)+(col-row)]=1;;
                board[row][col]='Q';
                solve(col+1,board,ans,leftrow,lowerdiagonal,upperdiagonal,n);
                leftrow[row]=0;
                lowerdiagonal[row+col]=0;
                upperdiagonal[(n-1)+(col-row)]=0;
                board[row][col]='.';

            }
        }
    }
}