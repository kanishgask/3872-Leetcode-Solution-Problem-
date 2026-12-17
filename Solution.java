
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Longest arithmetic subarray ending at i
        for (int i = 0; i < n; i++) {
            left[i] = 1;

            if (i > 0) {
                left[i] = 2;
            }

            if (i >= 2 &&
                nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest arithmetic subarray starting at i
        for (int i = n - 1; i >= 0; i--) {
            right[i] = 1;

            if (i < n - 1) {
                right[i] = 2;
            }

            if (i + 2 < n &&
                nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 2;

        // Extend an arithmetic subarray by replacing
        // one element at its boundary.
        for (int i = 0; i < n - 1; i++) {
            ans = Math.max(ans, left[i] + 1);
            ans = Math.max(ans, right[i + 1] + 1);
        }

        // Replace an element in the middle
        for (int i = 1; i < n - 1; i++) {

            int diff = nums[i + 1] - nums[i - 1];

            // Replacement must be an integer
            if (diff % 2 != 0) {
                continue;
            }

            int d = diff / 2;

            int l = 1;
            int r = 1;

            // Extend to the left
            if (i >= 2 &&
                nums[i - 1] - nums[i - 2] == d) {
                l = left[i - 1];
            }

            // Extend to the right
            if (i + 2 < n &&
                nums[i + 2] - nums[i + 1] == d) {
                r = right[i + 1];
            }

            ans = Math.max(ans, l + 1 + r);
        }

        return Math.min(ans, n);
    }
}
