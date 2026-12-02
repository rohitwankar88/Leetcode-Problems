class Solution {
    public long countPairs(int[] nums, int k) {
        long count = 0;
        //Store frequencies of GCD values
        Map<Integer, Integer> freq = new HashMap<>();

        //Find all divisors of k
        List<Integer> divisors = new ArrayList<>();
        for(int d = 1;d*d<=k;d++){
            if(k%d == 0){
                divisors.add(d);
                if(d != k/d){
                    divisors.add(k/d);
                }
            }
        }
    for(int num : nums){
        int g = gcd(num, k);
        
        //Check previously encountered GCD values
        for(int d : divisors){
            if((long) g * d % k == 0){
                count += freq.getOrDefault(d, 0);
            }
        }
        //Store current GCD
        freq.put(g, freq.getOrDefault(g, 0)+ 1);
    }
    return count;
}
private int gcd(int a, int b){
    while (b != 0){
        int temp = b;
        b = a % b;
        a = temp;
    }
    return a;
  }
}