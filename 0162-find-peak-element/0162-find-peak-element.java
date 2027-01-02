class Solution {
    public int findPeakElement(int[] nums) {
      int left = 0;
      int right = nums.length - 1;
      while(left < right){
        int mid = left + (right - left)/2;

        if(nums[mid] > nums[mid + 1]){
            // We are on a downward slope; a peak must be at mid or to the left
            right = mid;
        }else{
            //We are on an upward slope; a peak must be strictly to the right 
            left = mid + 1;
        }
      }
      //When left == right, we have converged on a peak index
      return left;
    }
}