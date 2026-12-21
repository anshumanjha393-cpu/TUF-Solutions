class Solution {
    public int maxMeetings(int[] start, int[] end) {
       //your code goes here
       int[] duration=new int[ start.length];
       for(int i=0;i<start.length;i++){
        duration[i]=end[i]-start[i];
       }
      List< List<Integer>> ans=new ArrayList<>();
      for(int i=0;i<start.length;i++){
        List<Integer> temp=new ArrayList<>();
        temp.add(duration[i]);
        temp.add(start[i]);
        temp.add(end[i]);
        ans.add(temp);
      }
      ans.sort((a,b)->Integer.compare(a.get(2),b.get(2)));
    //   ans.sort((a,b)->Integer.compare(b.get(0),a.get(0)));
    int total=1;
    int time_completed=ans.get(0).get(2);
    for(int i=1;i<ans.size();i++){
        List<Integer> curr=ans.get(i);
        int time=curr.get(0);
        int s=curr.get(1);
        int e=curr.get(2);
        if(s>time_completed){
            total++;
            time_completed=e;


        }else{
            continue;
        }
    }
    return total;
    }
}