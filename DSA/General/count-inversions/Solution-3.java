class Solution {
    public long numberOfInversions(int[] nums) {
        return mergesort(nums, 0, nums.length - 1);
    }

    private long mergesort(int[] nums, int low, int high) {
        long count = 0;
        if (low >= high) return count;
        int mid =  (high + low) / 2;
        count += mergesort(nums, low, mid);
        count += mergesort(nums, mid + 1, high);
        count += merge(nums, low, mid, high);
        return count;
    }

    private long merge(int[] nums, int low, int mid, int high) {
        List<Integer> temp = new ArrayList<>();
        int left = low;
        int right = mid + 1;
        long count = 0;

        while (left <= mid && right <= high) {
            if (nums[left] <= nums[right]) {
                temp.add(nums[left]);
                left++;
            } else {
                temp.add(nums[right]);
                count += (mid - left + 1); // All remaining elements in left half form inversions
                right++;
            }
        }

        while (left <= mid) {
            temp.add(nums[left]);
            left++;
        }

        while (right <= high) {
            temp.add(nums[right]);
            right++;
        }

        for (int i = low; i <= high; i++) {
            nums[i] = temp.get(i - low);
        }

        return count;
    }
}