1class Solution {
2    public int countPrimes(int n) {
3        if (n <= 2) return 0;
4        boolean[] notPrime = new boolean[n];
5        for (int i = 2; i * i < n; i++) {
6            if (!notPrime[i]) {
7                for (int j = i * i; j < n; j += i) {
8                    notPrime[j] = true;
9                }
10            }
11        }
12        int count = 0;
13        for (int i = 2; i < n; i++) {
14            if (!notPrime[i]) { 
15                count++;
16            }
17        }
18        
19        return count;
20    }
21}