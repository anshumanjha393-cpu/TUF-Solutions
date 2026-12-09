class Solution {
    public List<String> generateBinaryStrings(int n) {
        // Your code goes here
        List<String> ans=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        rec(n,0,false,ans,sb);
        return ans;
        

    }
    private void rec(int n,int idx, boolean prevone,List<String> ans,StringBuilder sb){
        if(idx==n){
        

            ans.add(sb.toString());
            return;
            
        }
        sb.append('0');
        rec(n,idx+1,false,ans,sb);
        sb.deleteCharAt(sb.length()-1);
        if(!prevone)
        {
                sb.append('1');
        rec(n,idx+1,true,ans,sb);
        sb.deleteCharAt(sb.length()-1);
        }
    
    }
    
}