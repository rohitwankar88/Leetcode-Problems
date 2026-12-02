class Solution {
public:
    int majorityElement(vector<int>& nums) 
    {
        //size of the given array
        int n=nums.size();
        for(int i=0;i<n;i++)
        {
            //select element is nums[i]
            int cnt=0;
            for(int j=0;j<n;j++)
            {
                if(nums[i]==nums[j])
                {
                    cnt++;
                }
            }
            //check if the frequency is greater than n/2
            if(cnt> (n/2))
            {
                return nums[i];
            }
        }
        return -1;
    }
};