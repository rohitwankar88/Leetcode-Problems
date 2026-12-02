class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
        long MOD = 1_000_000_007;
        //Calculate LCM
        long lcm = (long) a / gcd(a, b)* b;
        long low = 1;
        long high = (long) n * Math.min(a, b);

        //Binary Search
        while(low < high){
            long mid = low + (high - low) / 2;

            //count magical numbers up to mid
            long count = mid / a + mid / b - mid / lcm;
            if(count < n){
                low = mid + 1;
            }else {
                high = mid;
            }
        }
        return (int)(low % MOD);
    }
    //GCD using Euclidean Algorithms
    private long gcd(long a, long b){
        while (b != 0){
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}