class Solution {
    public int findMaximumCookieStudents(int[] student, int[] cookie) {
        //your code goes here
        Arrays.sort(student);
        Arrays.sort(cookie);
        int i=0;
        int j=0;
        int count=0;
        while(i<student.length&&j<cookie.length){
            if(student[i]<=cookie[j]){
                count++;
                i++;
                j++;

            }else{
                j++;
            }

        }
        return count;
    }
}