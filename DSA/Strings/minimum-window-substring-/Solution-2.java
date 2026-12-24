class Solution {
    public String minWindow(String s, String t) {
        //your code goes here
        int minlength=Integer.MAX_VALUE;
        int startidx=-1;
        int l=0;
        int r=0;
        int count=0;
        int[] map=new int[256];
        for(int i=0;i<t.length();i++){
            map[t.charAt(i)]++;
        }
        while(r<s.length()){
            if(map[s.charAt(r)]>0) count=count+1;
            map[s.charAt(r)]--;
            while(count==t.length()){
                if((r-l)+1<minlength){
                    minlength=(r-l)+1;
                    startidx=l;
                }
                map[s.charAt(l)]++;
                if(map[s.charAt(l)]>0){
                    count=count-1;
                }
                l++;
            }
            r++;
        }
            return (startidx==-1)?"":s.substring(startidx,startidx+minlength);

    }
}