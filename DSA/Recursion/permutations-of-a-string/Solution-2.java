class Solution {
    public List<String> permuteUnique(String s) {
        // Your code goes here
        char[] arr=s.toCharArray();
        Arrays.sort(arr);
        s=new String(arr);
        List<String> ans=new ArrayList<>();
        boolean[] taken=new boolean[s.length()];
        StringBuilder sb=new StringBuilder();
        rec(s,sb,taken,ans);
        return ans;
      } 
      private void rec(String s, StringBuilder sb, boolean[] taken, List<String> ans) {
        if (sb.length() == s.length()) {
            ans.add(sb.toString());
            return;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!taken[i]) {
                if (i > 0 && s.charAt(i) == s.charAt(i - 1) && !taken[i - 1]) {
                    continue;
                }
                taken[i] = true;
                sb.append(s.charAt(i));
                rec(s, sb, taken, ans);
                taken[i] = false;
                sb.deleteCharAt(sb.length() - 1);
            }
        }
    }
       
}
