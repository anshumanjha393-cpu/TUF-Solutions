class Solution {
    public double fractionalKnapsack(int[] val, int[] wt, long cap) {
        // Your code goes here
        List<List<Double>> ans=new ArrayList<>();
        for(int i=0;i<val.length;i++){
            double ratio=(double) val[i]/wt[i];
            List<Double> temp=new ArrayList<>();
            temp.add(ratio);
            temp.add((double)val[i]);
            temp.add((double)wt[i]);
            ans.add(temp);
        }
        ans.sort((a,b)->Double.compare(b.get(0),a.get(0)));
        double total=0;
        for(int i=0;i<ans.size();i++){
            if(cap==0) break;
            List<Double> curr=ans.get(i);
            double profit=curr.get(1);
            double weight=curr.get(2);
            if(weight<cap){
                total+=profit;
                cap=cap-(long)weight;

            }
            else {
                total+=(profit/weight)*cap;
                cap=0;
                break;
            }
            

        }
        return total;

    }
}