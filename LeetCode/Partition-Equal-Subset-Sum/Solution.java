1class Solution {
2    public boolean canPartition(int[] nums) {
3        int tsum=0;
4        for(int num:nums){
5            tsum+=num;
6        }
7        if(tsum%2!=0){
8            return false;
9        }
10        int tar=tsum/2;
11        boolean[] dp=new boolean[tar+1];
12        dp[0]=true;
13        for(int num:nums){
14            for(int i=tar;i>=num;i--){
15                dp[i]=dp[i]||dp[i-num];
16            }
17        }
18        return dp[tar];
19
20        
21    }
22}