class Solution {
    public void moveZeroes(int[] nums) {
      int insertPos = 0;
       
       //1.Move all non-zero element forward while keeping relative order
       for(int i=0;i<nums.length;i++){
        if(nums[i] != 0){
            nums[insertPos] = nums[i];
            insertPos++;
        }
       }
       //2. Fill remaining slots with zeroes
       while(insertPos < nums.length){
        nums[insertPos] = 0;
        insertPos++;
       }
    }
}