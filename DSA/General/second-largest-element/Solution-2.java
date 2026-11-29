class Solution {
    public int secondLargestElement(int[] nums) {
        if (nums == null || nums.length < 2) {
            return -1;
        }

        int max = Integer.MIN_VALUE;
        int secMax = Integer.MIN_VALUE;

        for (int num : nums) {
            if (num > max) {
                secMax = max;
                max = num;
            } else if (num > secMax && num < max) {
                secMax = num;
            }
        }

        return (secMax == Integer.MIN_VALUE) ? -1 : secMax;
    }
}