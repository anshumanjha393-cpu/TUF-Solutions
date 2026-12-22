class Solution {
    public List<List<Integer>> merge(List<List<Integer>> intervals) {
        // Your code goes here
        intervals.sort((a,b)->Integer.compare(a.get(0),b.get(0)));
        if(intervals.size()<=1){
            return intervals;
        }
        List<List<Integer>> ans=new ArrayList<>();
        int i=0;
        int n=intervals.size();
        while(i<n){
            List<Integer> curr=intervals.get(i);
            int start=curr.get(0);
            int end=curr.get(1);
            int j=i+1;
            while(j<n&&intervals.get(j).get(0)<=end){
                end=Math.max(end,intervals.get(j).get(1));
                j++;
            }
            List<Integer> temp=new ArrayList<>();
            temp.add(start);
            temp.add(end);
            ans.add(temp);
            i=j;
        }
        return ans;
    }
}