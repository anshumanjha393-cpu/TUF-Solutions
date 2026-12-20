class Solution {    
    public int[] singleNumber(int[] nums) {        
        //your code goes here
        Set<Integer> map=new TreeSet<>();
        for(int num:nums){
            if(map.contains(num)){
                map.remove(num);
            }else{
                map.add(num);
            }
        }
        int[] ans=new int[2];
        int i=0;
        for(int num:map){
            ans[i]=num;
            i++;
        }
        return ans;
    }
}