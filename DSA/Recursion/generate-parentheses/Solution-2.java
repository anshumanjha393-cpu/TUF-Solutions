class Solution {
    public List<String> generateParenthesis(int n) {
        //your code goes here
        List<String> ans=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        rec(n,0,0,sb,ans);
        return ans;

    }
    private void rec(int n,int open, int close,StringBuilder sb,List<String> ans){
        if(sb.length()==2*n){
        ans.add( sb.toString());
        return;
        }
        if(open<n){
            sb.append('(');
            rec(n,open+1,close,sb,ans);
            sb.deleteCharAt(sb.length()-1);
        }
        if(close<open){
            sb.append(')');
            rec(n,open,close+1,sb,ans);
             sb.deleteCharAt(sb.length()-1);
        }
    }
}