1class Solution {
2    public boolean isPowerOfFour(int n) {
3        if (n <= 0) return false;
4
5        while (n > 1) {
6            if ((n & 3) != 0) return false;
7            n >>= 2;
8        }
9
10        return true;
11    }
12}