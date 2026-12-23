class Solution {    
    public int numberOfSubstrings(String s) {
        //your code goes here
        int count=0;
        // List<String> ans=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            Set<Character > map=new HashSet<>();
            for(int j=i;j<s.length();j++){
                map.add(s.charAt(j));
                // String sub=s.substring(i,j+1);
                if(map.size()==3){
                    count++;
                }else{
                    continue;
                }
            }
        }
        return count;
    }
}