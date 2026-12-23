class Solution {
    public int totalFruits(int[] fruits) {
        //your code goes here
        //optimized;
        int l=0;
        int r=0;
        int maxlen=0;
        int n=fruits.length;
        Map<Integer,Integer> map=new HashMap<>();
        while(r<n){
            map.put(fruits[r],map.getOrDefault(fruits[r],0)+1);
            if(map.size()>2){
                int key=fruits[l];
                map.put(key,map.get(key)-1);
                if(map.get(key)==0){
                    map.remove(key);
                }
                l++;
            }
            maxlen=Math.max(maxlen,(r-l)+1);
            r++;
        }
        return maxlen;
    }
}