class Solution {
    public int maxMeetings(int[] start, int[] end) {
       //your code goes here
       List<List<Integer>> ans = new ArrayList<>();
for (int i = 0; i < start.length; i++) {
    List<Integer> temp = new ArrayList<>();
    temp.add(start[i]);
    temp.add(end[i]);
    ans.add(temp);
}

ans.sort((a, b) -> Integer.compare(a.get(1), b.get(1)));

int total = 1;
int time_completed = ans.get(0).get(1);
for (int i = 1; i < ans.size(); i++) {
    List<Integer> curr = ans.get(i);
    int s = curr.get(0);
    int e = curr.get(1);
    if (s > time_completed) {
        total++;
        time_completed = e;
    } else {
        continue;
    }
}
return total;
    }
}