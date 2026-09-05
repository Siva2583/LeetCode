1class Solution {
2    public int[] buildArray(int[] nums) {
3        int n=nums.length;
4        int[] res=new int[n];
5        for(int i=0;i<n;i++){
6            res[i]=nums[nums[i]];
7        }
8        return res;
9        
10    }
11}