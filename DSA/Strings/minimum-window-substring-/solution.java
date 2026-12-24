class Solution {
    public String minWindow(String s, String t) {
        //your code goes here
        int startidx=-1;
        int minlength=Integer.MAX_VALUE;
        for(int i=0;i<s.length();i++){
            int[] map=new int[256];
            int count=0;
            for(int j=0;j<t.length();j++){
                map[t.charAt(j)]++;
            }
            for(int j=i;j<s.length();j++){
                if(map[s.charAt(j)]>0){
                    count=count+1;
                }
                map[s.charAt(j)]--;
                if(count==t.length()){
                    if((j-i)+1<minlength){
                        minlength=(j-i)+1;
                        startidx=i;
                        break;
                    }
                }
            }
        }
        return startidx == -1 ? "" : s.substring(startidx, startidx + minlength);

    }
}