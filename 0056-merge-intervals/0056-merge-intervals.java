class Solution {
    public int[][] merge(int[][] intervals) {
        if(intervals.length <= 1){
            return intervals;
        }
        //Sort intervals by start time in ascending order
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] current = intervals[0];
        merged.add(current);

        for(int[] next : intervals){
            //overlap condtion: next interval start before or at current interval's end
            if(next[0] <= current[1]){
            //Mutate end in-place without extra list lookups/allocations
            current[1] = Math.max(current[1], next[1]);
            }else{
                current = next;
                merged.add(current);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
}