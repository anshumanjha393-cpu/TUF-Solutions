class Solution {
    public int maxScore(int[] cardScore, int k) {
        //your code goes here
        int n=cardScore.length;
        int lsum=0;
        int rsum=0;
        int max=0;
        for(int i=0;i<k;i++){
            lsum+=cardScore[i];
        }
        max=lsum;
        int j=n-1;//rightindex;
        for(int i=k-1;i>=0;i--){
            lsum-=cardScore[i];
            rsum+=cardScore[j];
            j--;
            max=Math.max(max,lsum+rsum);
        }
        return max;

        
    }
}