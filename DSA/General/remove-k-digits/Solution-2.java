class Solution {
    public String removeKdigits(String nums, int k) {
        Stack<Character> s=new Stack<>();
        for(int i=0;i<nums.length();i++){
            char ch=nums.charAt(i);
            while(!s.isEmpty()&&k>0&&ch<s.peek()){
                s.pop();
                k--;
            }
            s.push(ch);
        }
        while(!s.isEmpty()&&k>0){
            s.pop();
            k--;
        }
        StringBuilder sb=new StringBuilder();
        while(!s.isEmpty()){
            sb.append(s.pop());}
        
        String rev=sb.reverse().toString();
        int i=0;
        while(i<rev.length()&&rev.charAt(i)=='0'){
            i++;
        }
        String res=rev.substring(i);
       return  (res.isEmpty())?"0":res;
        

       
    }
}