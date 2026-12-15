class Solution {
    boolean graphColoring(int[][] edges, int m, int n) {
        //your code goes here
        int[] color=new int[n];
        return rec(edges,m,n,0,color);
        
    }
    private boolean rec(int[][] edges,int m,int n,int node,int[] color){
        if(node==n) return true;
        for(int val=1;val<=m;val++){
            if (cancolor(edges,node ,val,color)){
                color[node]=val;
               if( rec(edges,m,n,node+1,color)==true){
                return true;
               }else{
                color[node]=0;
               }
                

            }

        }
            return false;
    }
    private boolean cancolor(int[][] edges,int node,int val,int[] color){
        for(int[] edge:edges){
            if(edge[0]==node&&color[edge[1]]==val)return false;
            if(edge[1]==node&&color[edge[0]]==val)return false;
        }
        return true;
    }
}