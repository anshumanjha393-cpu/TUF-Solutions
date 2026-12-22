class Solution {
    public boolean isValid(String s) {
        //your code goes here
        int min=0;
        int max=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                min=min+1;
                max=max+1;

            }else if(s.charAt(i)==')'){
                min=min-1;
                max=max-1;
            }else{
                min=min-1;
                max=max+1;
            }
            if(min<0)min=0;
            if(max<0) return false;
    }
    return min==0;

    }
}