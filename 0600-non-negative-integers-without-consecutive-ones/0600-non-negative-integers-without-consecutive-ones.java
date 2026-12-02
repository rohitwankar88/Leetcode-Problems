class Solution {
    public int findIntegers(int n) {
        int[] dp = new int[32];

        //Step 1: Build Fibonacci DP
        dp[0] = 1;
        dp[1] = 2;

        for(int i = 2;i < 32;i++){
            dp[i]= dp[i-1]+dp[i-2];
        }
        //Step 2: Traverse bits from left to right
        int ans = 0;
        int prevBit = 0;
        for(int i=30; i>= 0;i--){
            if((n & (1 <<i)) != 0){
                //count valid numbers with this bit as 0
                ans += dp[i];

                //Consecutive ones found
                if(prevBit == 1){
                    return ans;
                }
                prevBit = 1;
            }else{
                prevBit = 0;
            }
        }
        //Include n itself
        return ans + 1;
    }
}