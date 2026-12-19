class Solution {
    public int minBitsFlip(int start, int goal) {
        //your code goes here
        int ans=start^goal;
        int count=0;
        while(ans>0){
            count++;
            ans=ans&(ans-1);
        }
        return count;
    }
}