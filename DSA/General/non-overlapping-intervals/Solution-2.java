class Solution {
    public int MaximumNonOverlappingIntervals(int[][] intervals) {
        //your code goes here
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
        int total=1;
        int time_completed=intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            int start=intervals[i][0];
            int end=intervals[i][1];
            if(start>=time_completed){
                total++;
                time_completed=end;
            }
        }
        return intervals.length-total;
    }
}