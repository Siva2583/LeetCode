1class Solution {
2    public int findTargetSumWays(int[] nums, int t) {
3        int a=helper(nums,0,0,t);
4        return a;
5        
6    }
7    public static int helper(int[] nums,int i,int cursum,int t){
8        if(i==nums.length){ return (cursum==t)?1:0;}
9        int add=helper(nums,i+1,cursum+nums[i],t);
10        int sub=helper(nums,i+1,cursum-nums[i],t);
11        return add+sub;
12
13    }
14}