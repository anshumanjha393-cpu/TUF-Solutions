class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> temp = new ArrayList<>();
        StringBuilder sb = new StringBuilder(s);
        
        rec(0, ans, temp, sb);
        return ans;
    }

    private void rec(int idx, List<List<String>> ans, List<String> temp, StringBuilder sb) {
        if (idx == sb.length()) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = idx; i < sb.length(); i++) {
            String sub = sb.substring(idx, i + 1);
            String rev = new StringBuilder(sub).reverse().toString();
            
            if (sub.equals(rev)) {
                temp.add(sub);
                rec(i + 1, ans, temp, sb);
                temp.remove(temp.size() - 1); // backtrack
            }
        }
    }
}