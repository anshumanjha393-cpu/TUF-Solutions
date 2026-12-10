class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        //your code goes here
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        rec(k,n,1,temp,ans);
        return ans;

    }
    private void rec(int k,int n,int val,List<Integer> temp,List<List<Integer>> ans){
        if(temp.size()==k){
            if(n==0){
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        if(val>=1&&val<=9){
            n-=val;
            temp.add(val);
            rec(k,n,val+1,temp,ans);
            n+=val;
            temp.remove(temp.size()-1);
            rec(k,n,val+1,temp,ans);
        }



    }
}