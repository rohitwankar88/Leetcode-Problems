class Solution {
    public int consecutiveNumbersSum(int n) {
        int count = 0;
        // k = consecutive numbers ki sankhya (1 se shuru)
        for(int k=1;k*(k-1)/2<n;k++){
            int remaining = n-k*(k-1)/2;
            if(remaining % k == 0){
                count++;
            }
        } 
         return count;
    }
}