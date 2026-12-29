class Solution {
    public int[] asteroidCollision(int[] nums) {
        int n = nums.length;
        boolean[] destroyed = new boolean[n];

        for (int j = 0; j < n; j++) {
            if (nums[j] < 0) {
                for (int i = j - 1; i >= 0; i--) {
                    if (destroyed[i]) continue;
                    if (nums[i] < 0) break; 

                    int val1 = Math.abs(nums[i]);
                    int val2 = Math.abs(nums[j]);

                    if (val1 > val2) {
                        destroyed[j] = true;
                        break; 
                    } else if (val1 < val2) {
                        destroyed[i] = true; 
                    } else {
                        destroyed[i] = true;
                        destroyed[j] = true;
                        break; 
                    }
                }
            }
        }

        int count = 0;
        for (boolean d : destroyed) {
            if (!d) count++;
        }

        int[] res = new int[count];
        int idx = 0;
        for (int i = 0; i < n; i++) {
            if (!destroyed[i]) {
                res[idx++] = nums[i];
            }
        }
        return res;
    }
}