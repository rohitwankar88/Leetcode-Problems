class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] lastSeen = new int[128]; // Stores 1-based index of last occurrence
        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            
            // Jump left directly past the previous occurrence if it's inside the current window
            if (lastSeen[c] > left) {
                left = lastSeen[c];
            }
            
            int currentLen = right - left + 1;
            if (currentLen > maxLen) {
                maxLen = currentLen;
            }
            
            // Store right + 1 so default 0 cleanly means "not seen yet"
            lastSeen[c] = right + 1;
        }

        return maxLen;
    }
}