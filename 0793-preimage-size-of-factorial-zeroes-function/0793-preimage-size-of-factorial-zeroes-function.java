class Solution {
    public int preimageSizeFZF(int k) {
        return (int) (findK(k + 1L) - findK(k));
    }
    private long findK(long k){
        long left = 0;
        long right = 5 * k;
        while(left < right){
        long mid = left + (right - left) / 2;
        if(countZeroes(mid) < k){
            left = mid + 1;
        }else{
            right = mid;
          }
        }
        return left;
    }
    private long countZeroes(long n){
        long count = 0;
        while(n > 0){
            n /= 5;
            count += n;
        }
        return count;
    }
}