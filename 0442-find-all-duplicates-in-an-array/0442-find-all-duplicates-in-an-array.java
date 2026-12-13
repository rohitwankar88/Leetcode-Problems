import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> duplicates = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            int val = Math.abs(nums[i]);
            int targetIndex = val - 1;

            if (nums[targetIndex] < 0) {
                duplicates.add(val);
            } else {
                nums[targetIndex] = -nums[targetIndex];
            }
        }

        return duplicates;
    }
}