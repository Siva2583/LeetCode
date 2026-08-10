1class Solution {
2    public int minCostClimbingStairs(int[] cost) {
3        int prev2 = cost[0];
4        int prev1 = cost[1];
5        
6        for (int i = 2; i < cost.length; i++) {
7            int curr = cost[i] + Math.min(prev1, prev2);
8            prev2 = prev1;
9            prev1 = curr;
10        }
11        
12        return Math.min(prev1, prev2);
13    }
14}