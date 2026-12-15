class Solution {
    boolean graphColoring(int[][] edges, int m, int n) {
        //your code goes here
        int[] color=new int[n];
        return cancolor(m,n,0,color,edges);

    }
    private boolean cancolor(int m,int n,int node,int[] color,int[][] edges){
        if(node==n)return true;
        for(int val=1;val<=m;val++){
            if(possible(edges,val,node,color)){
                color[node]=val;
                if(cancolor(m,n,node+1,color,edges)==true){
                    return true;
                }
                else{
                    color[node]=0;
                }
            }
        }
        return false;
    }
    private boolean possible(int[][] edges,int val,int node,int[] color){
        for(int[] edge:edges){
            if(edge[0]==node&&color[edge[1]]==val){
                return false;
            }
             if(edge[1]==node&&color[edge[0]]==val){
                return false;
            }
        }
        return true;
    }
}