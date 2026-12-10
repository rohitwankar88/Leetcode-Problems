class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n; // Handle k > n
        
        int count = 0;
        for (int start = 0; count < n; start++) {
            int current = start;
            int prevValue = nums[start];
            
            do {
                int next = (current + k) % n;
                int temp = nums[next];
                nums[next] = prevValue;
                prevValue = temp;
                current = next;
                count++;
            } while (current != start);
        }
    }
}