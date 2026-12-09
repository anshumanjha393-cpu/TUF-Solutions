class Solution {
    public List<String> generateBinaryStrings(int n) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        rec(n, 0, ans, sb);

        List<String> result = new ArrayList<>();
        for (String s : ans) {
            boolean hasConsecutiveOnes = false;
            for (int j = 1; j < s.length(); j++) {
                if (s.charAt(j) == '1' && s.charAt(j - 1) == '1') {
                    hasConsecutiveOnes = true;
                    break;
                }
            }
            if (!hasConsecutiveOnes) {
                result.add(s);
            }
        }
        return result;
    }

    private void rec(int n, int idx, List<String> ans, StringBuilder sb) {
        if (idx == n) {
            ans.add(sb.toString());
            return;
        }

        sb.append('0');
        rec(n, idx + 1, ans, sb);
        sb.deleteCharAt(sb.length() - 1);

        sb.append('1');
        rec(n, idx + 1, ans, sb);
        sb.deleteCharAt(sb.length() - 1);
    }
}