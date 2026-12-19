class Solution {
    public int countSetBits(int n) {
        // Your code goes here
        int count=0;
        StringBuilder sb=new StringBuilder();
        String s=convert(n,sb);
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1')count++;
        }
        return count;
    }
    private String convert(int n,StringBuilder sb){
        while(n>0){
            if(n%2==1){
                sb.append('1');
            }else{
                sb.append('0');
            }
            n=n/2;
        }
        String rev=new StringBuilder(sb).reverse().toString();
        return rev;
    }
}