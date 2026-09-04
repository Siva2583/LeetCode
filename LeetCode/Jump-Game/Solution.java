1class Solution {
2    public boolean canJump(int[] nums) {
3        int n=nums.length;
4        int maxi=0;
5        for(int i=0;i<n;i++){
6            if(i>maxi) return false;
7            maxi=Math.max(maxi,i+nums[i]);
8            if(maxi>=n-1) return true;
9
10        }
11        return false;
12    }
13}