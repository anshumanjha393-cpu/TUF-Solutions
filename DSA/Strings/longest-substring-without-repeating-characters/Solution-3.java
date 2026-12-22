class Solution {
    public int longestNonRepeatingSubstring(String s) {
        //your code goes here
        boolean[] seen=new boolean[26];
        int i=0;
        int j=0;
        int max=0;
        while(j<s.length()){
            char ch=s.charAt(j);
            while(seen[ch-'a']){
                seen[s.charAt(i)-'a']=false;
                i++;
            }
            seen[ch-'a']=true;
            max=Math.max(max,(j-i)+1);
            j++;
        }
        return max;
    }
}