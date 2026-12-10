class Solution {
public:
    int singleNumber(vector<int>& nums) {
        int abc=0;
        for(int i=0;i<nums.size();i++){
         abc = abc ^ nums[i];
        }
        return abc;
    }
};