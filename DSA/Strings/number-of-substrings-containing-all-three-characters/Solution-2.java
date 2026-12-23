class Solution {    
    public int numberOfSubstrings(String s) {
        //your code goes here
        int count=0;
        for(int i=0;i<s.length();i++){
            int[] map={0,0,0};
            for(int j=i;j<s.length();j++){
                map[s.charAt(j)-'a']=1;
                if(map[0]+map[1]+map[2]==3){
                    count=count+1;
                }
            }
        }
        return count;
    }
}