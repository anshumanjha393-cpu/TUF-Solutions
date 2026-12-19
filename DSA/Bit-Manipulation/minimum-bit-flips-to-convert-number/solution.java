class Solution {
    public int minBitsFlip(int start, int goal) {
        String start_s = convert(start);
        String goal_s = convert(goal);

        while (start_s.length() < goal_s.length()) {
            start_s = "0" + start_s;
        }
        while (goal_s.length() < start_s.length()) {
            goal_s = "0" + goal_s;
        }

        int count = 0;
        for (int i = 0; i < goal_s.length(); i++) {
            if (start_s.charAt(i) != goal_s.charAt(i)) {
                count++;
            }
        }
        return count;
    }

    private String convert(int n) {
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            sb.append(n % 2 == 1 ? '1' : '0');
            n = n / 2;
        }
        return sb.reverse().toString();
    }
}