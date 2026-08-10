1class Solution {
2    private static int[] dp;
3    public static int find(int n){
4        if(n<=2) return n;
5        if(dp[n]!=-1){
6            return dp[n];
7        }
8        dp[n]=find(n-1)+find(n-2);
9        return dp[n];
10
11    }
12    public int climbStairs(int n) {
13        dp=new int[n+1];
14        Arrays.fill(dp,-1);
15        return find(n);
16        
17    }
18}