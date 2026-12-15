class Solution {
    public double findMaxAverage(int[] nums, int k) {
        // 1. Compute the sum of the first window of size k
        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        // Initialize maxSum to the first window's sum (handles all-negative arrays)
        long maxSum = windowSum;

        // 2. Slide the window from index k to the end of the array
        for (int i = k; i < nums.length; i++) {
            // Add incoming right element, subtract outgoing left element
            windowSum += nums[i] - nums[i - k];
            if (windowSum > maxSum) {
                maxSum = windowSum;
            }
        }

        // 3. Cast to double to avoid integer division truncation
        return (double) maxSum / k;
    }
}