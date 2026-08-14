1class Solution {
2    public int findTargetSumWays(int[] nums, int t) {
3        int csum=0;
4        for(int num:nums){
5            csum+=num;
6        }
7        if(csum<Math.abs(t) || (t+csum)%2!=0){
8            return 0;
9        }
10        int p=((t+csum)/2);
11        int[] dp=new int[p+1];
12        dp[0]=1;
13        for(int num:nums){
14            for(int i=p;i>=num;i--){
15                dp[i]+=dp[i-num];
16            }
17
18        }
19        return dp[p];
20
21        
22    }
23}