class Solution {
    public int characterReplacement(String s, int k) {
        //your code goes here
        //optimized code 
        int maxlen=0;
        int l=0;
        int r=0;
        int[] map=new int[26];
        int maxfreq=0;
        while(r<s.length()){
            map[s.charAt(r)-'A']++;
            maxfreq=Math.max(maxfreq, map[s.charAt(r)-'A']);
            while((r-l)+1-maxfreq>k){
                map[s.charAt(l)-'A']--;
                maxfreq=0;
                for(int i=0;i<26;i++){
                    maxfreq=Math.max(maxfreq,map[i]);
                }
                l++;
            }
            if((r-l)+1-maxfreq<=k){
                maxlen=Math.max(maxlen,(r-l)+1);
            }
            r++;
        }
        return maxlen;
    }
}