1class Solution {
2    public int missingNumber(int[] nums) {
3        Arrays.sort(nums);
4        if(nums[nums.length-1]!=nums.length) return nums.length;
5        for(int i=0;i<nums.length;i++){
6            if((nums[i]^i)!=0){
7                return i;
8            }
9        }
10        return -1;
11    }
12}