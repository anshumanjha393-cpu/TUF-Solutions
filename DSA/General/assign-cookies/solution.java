class Solution {
    public int findMaximumCookieStudents(int[] student, int[] cookie) {
        //your code goes here
        Arrays.sort(student);
        Arrays.sort(cookie);
        int count=0;
        boolean[] assign=new boolean[cookie.length];
        for(int i=0;i<student.length;i++){
            for(int j=0;j<cookie.length;j++){
                if(student[i]<=cookie[j]&&!assign[j]){
                    count++;
                    assign[j]=true;
                    break;
                }
            }
        }
        return count;
    }
}