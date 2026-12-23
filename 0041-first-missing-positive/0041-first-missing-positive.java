class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        // 1. Replace out-of-range values (<= 0 or > n) with a harmless placeholder (n + 1)
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = n + 1;
            }
        }

        // 2. Use the sign of nums[val - 1] to mark that `val` is present
        for (int i = 0; i < n; i++) {
            int val = Math.abs(nums[i]);
            if (val <= n) {
                int idx = val - 1;
                if (nums[idx] > 0) {
                    nums[idx] = -nums[idx];
                }
            }
        }

        // 3. The first index with a positive value reveals the missing positive
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }

        return n + 1;
    }
}