class Solution {
    public int[][] insertNewInterval(int[][] intervals, int[] newinterval) {
        //your code goes here
        // int[][] ans=new int[intervals.length+1][1];
      List<int[]> ans = new ArrayList<>();
int i = 0;
int n = intervals.length;

while (i < n && intervals[i][1] < newinterval[0]) {
    ans.add(intervals[i]);
    i++;
}

while (i < n && intervals[i][0] <= newinterval[1]) {
    newinterval[0] = Math.min(newinterval[0], intervals[i][0]);
    newinterval[1] = Math.max(newinterval[1], intervals[i][1]);
    i++;
}
ans.add(newinterval);

while (i < n) {
    ans.add(intervals[i]);
    i++;
}

int[][] res = new int[ans.size()][2];
for (int k = 0; k < ans.size(); k++) {
    int[] curr = ans.get(k);
    res[k][0] = curr[0];
    res[k][1] = curr[1];
}
return res;
    }
}