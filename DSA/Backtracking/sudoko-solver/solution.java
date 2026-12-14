class Solution {
    public void solveSudoku(char[][] board) {
        //your code goes here
        solve(board);

    }
    private boolean solve(char[][] board){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    for(char val='1';val<='9';val++){
                        if(isvalid(board,i,j,val)){
                            board[i][j]=val;
                            if(solve(board)==true){
                                return true;
                            }
                            else{
                                board[i][j]='.';
                            }
                        }
                    }
                return false;
                }
                // return true;
            }
        }
        return true;
    }
    private boolean isvalid(char[][] board,int row,int col,char val){
        for(int i=0;i<9;i++){
            if(board[row][i]==val) return false;
            if(board[i][col]==val)return false;
            if(board[3*(row/3)+i/3][3*(col/3)+i%3]==val) return false;
        }
        return true;
    }
}