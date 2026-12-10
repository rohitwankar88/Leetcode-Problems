class Solution {
public:
    int minOperations(vector<int>& V, int k) {
        sort(V.begin(), V.end());
        int c = 0;
        int n = V.size();
        for (int i = 0; i < n; i++) {
            if (V[i] >= k)
                return c;
            c++;
        }
        return c;
    }
};