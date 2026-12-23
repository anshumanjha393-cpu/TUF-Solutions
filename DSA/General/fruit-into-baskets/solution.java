class Solution {
    public int totalFruits(int[] fruits) {
        //your code goes here
        int maxlen=0;
        for(int i=0;i<fruits.length;i++){
        Set<Integer> map=new HashSet<>();
        for(int j=i;j<fruits.length;j++){
            map.add(fruits[j]);
            if(map.size()<=2){
                maxlen=Math.max(maxlen,(j-i)+1);
            }else{
                break;
            }
        }
            
        }
        return maxlen;
    }
}