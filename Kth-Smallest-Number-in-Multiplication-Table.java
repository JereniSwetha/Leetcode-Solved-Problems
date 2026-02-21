1class Solution {
2    public int findKthNumber(int m, int n, int k) {
3    	int L = 1 , H = m * n + 1;
4    	while (L < H) {
5    	    int M = L + (H - L) / 2;
6    	    int c = count(M, m, n);
7    	    if (c >= k) H = M;
8            else L = M + 1;
9    	}
10        
11    	return H;
12    }
13    
14    private int count(int v, int m, int n) {
15	int count = 0;
16	for (int i = 1; i <= m; i++) {
17	    int temp = Math.min(v / i , n);
18	    count += temp;
19	}
20	return count;
21    }
22}