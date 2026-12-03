class Solution {
    public double median(int[] arr1, int[] arr2) {
        int l1 = arr1.length;
        int l2 = arr2.length;

        // Allocate space for all elements from both arrays
        int[] ans = new int[l1 + l2];

        int i = 0; // Pointer for arr1
        int j = 0; // Pointer for arr2
        int k = 0; // Pointer for merged array ans

        // Merge elements in sorted order while both arrays have remaining items
        while (i < l1 && j < l2) {
            if (arr1[i] <= arr2[j]) {
                ans[k] = arr1[i];
                i++;
            } else {
                ans[k] = arr2[j];
                j++;
            }
            k++;
        }

        // Copy any remaining elements from arr1
        while (i < l1) {
            ans[k] = arr1[i];
            i++;
            k++;
        }

        // Copy any remaining elements from arr2
        while (j < l2) {
            ans[k] = arr2[j];
            j++;
            k++;
        }

        int total = ans.length;

        // If total length is even, return the average of the two middle elements
        // Cast to double (or divide by 2.0) to prevent integer division truncation
        if (total % 2 == 0) {
            return (ans[total / 2 - 1] + ans[total / 2]) / 2.0;
        } else {
            // If total length is odd, return the exact middle element
            return ans[total / 2];
        }
        // Removed unreachable "return -1;" since both if and else already return
    }
}